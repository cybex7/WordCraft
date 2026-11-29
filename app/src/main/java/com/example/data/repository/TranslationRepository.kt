package com.example.data.repository

import android.util.Log
import com.example.data.local.TranslationCacheEntity
import com.example.data.local.WordCraftDao
import com.example.data.model.LanguageOption
import com.example.data.model.OfflineTranslationCatalog
import com.example.data.model.TranslatedWordData
import com.example.data.model.WordEntry
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.generationConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "TranslationRepository"

sealed interface TranslationResult {
    data class Success(val data: TranslatedWordData) : TranslationResult
    data class Error(val message: String) : TranslationResult
}

class TranslationRepository(
    private val dao: WordCraftDao
) {
    private val translationSchema = Schema.obj(
        properties = mapOf(
            "translatedWord" to Schema.string(
                description = "Natural translation of the English vocabulary word in the target native language"
            ),
            "translatedDefinition" to Schema.string(
                description = "Clear, natural translation of the English definition in the target native language"
            ),
            "translatedSynonyms" to Schema.array(
                items = Schema.string(),
                description = "Translated synonyms in the target native language matching the English synonyms list"
            ),
            "translatedAntonyms" to Schema.array(
                items = Schema.string(),
                description = "Translated antonyms in the target native language matching the English antonyms list"
            )
        )
    )

    private val model by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.8-flash",
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = translationSchema
                temperature = 0.2f
            }
        )
    }

    suspend fun translateWord(
        entry: WordEntry,
        targetLanguage: LanguageOption
    ): TranslationResult {
        val wordKey = entry.word.uppercase()
        val langCode = targetLanguage.code.lowercase()

        // 1. Check pre-bundled offline translation catalog first (instant, zero network needed)
        OfflineTranslationCatalog.get(wordKey, targetLanguage)?.let { offlineData ->
            return TranslationResult.Success(offlineData)
        }

        // 2. Check local Room cache for previously fetched translations of other languages
        val cached = dao.getCachedTranslation(wordKey, langCode)
        if (cached != null) {
            return TranslationResult.Success(
                TranslatedWordData(
                    word = wordKey,
                    languageCode = langCode,
                    languageName = targetLanguage.englishName,
                    isRtl = targetLanguage.isRtl,
                    translatedWord = cached.translatedWord,
                    translatedDefinition = cached.translatedDefinition,
                    translatedSynonyms = parsePipeList(cached.translatedSynonymsPipe),
                    translatedAntonyms = parsePipeList(cached.translatedAntonymsPipe)
                )
            )
        }

        // 2. Fetch accurate contextual translation from Firebase AI Logic (Gemini)
        val prompt = buildString {
            appendLine("Translate the following English vocabulary learning card accurately and naturally into ${targetLanguage.englishName} (${targetLanguage.nativeName}).")
            appendLine("Use idiomatic, learner-friendly phrasing in ${targetLanguage.englishName} script only.")
            appendLine("English Word: ${entry.word.lowercase()} (${entry.partOfSpeech})")
            appendLine("English Definition: ${entry.definition}")
            appendLine("English Synonyms: ${entry.synonyms.joinToString(", ").ifEmpty { "none" }}")
            appendLine("English Antonyms: ${entry.antonyms.joinToString(", ").ifEmpty { "none" }}")
            appendLine("Return an empty array for translatedAntonyms if English Antonyms is none.")
        }

        return try {
            val response = withTimeout(60_000L) {
                model.generateContent(prompt)
            }
            val rawJson = response.text
            if (rawJson.isNullOrBlank()) {
                return TranslationResult.Error("Translation service returned an empty response. Please try again.")
            }

            val json = JSONObject(rawJson)
            val translatedWord = json.optString("translatedWord").trim()
            val translatedDefinition = json.optString("translatedDefinition").trim()
            val synonymsJson = json.optJSONArray("translatedSynonyms")
            val antonymsJson = json.optJSONArray("translatedAntonyms")

            val translatedSynonyms = buildList {
                if (synonymsJson != null) {
                    for (i in 0 until synonymsJson.length()) {
                        val s = synonymsJson.optString(i).trim()
                        if (s.isNotEmpty()) add(s)
                    }
                }
            }
            val translatedAntonyms = buildList {
                if (antonymsJson != null) {
                    for (i in 0 until antonymsJson.length()) {
                        val a = antonymsJson.optString(i).trim()
                        if (a.isNotEmpty()) add(a)
                    }
                }
            }

            if (translatedWord.isEmpty() || translatedDefinition.isEmpty()) {
                return TranslationResult.Error("Received incomplete translation. Please retry.")
            }

            // Persist to Room cache
            dao.upsertTranslation(
                TranslationCacheEntity(
                    word = wordKey,
                    languageCode = langCode,
                    translatedWord = translatedWord,
                    translatedDefinition = translatedDefinition,
                    translatedSynonymsPipe = translatedSynonyms.joinToString("|"),
                    translatedAntonymsPipe = translatedAntonyms.joinToString("|")
                )
            )

            TranslationResult.Success(
                TranslatedWordData(
                    word = wordKey,
                    languageCode = langCode,
                    languageName = targetLanguage.englishName,
                    isRtl = targetLanguage.isRtl,
                    translatedWord = translatedWord,
                    translatedDefinition = translatedDefinition,
                    translatedSynonyms = translatedSynonyms,
                    translatedAntonyms = translatedAntonyms
                )
            )
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Translation timed out for $wordKey -> $langCode", e)
            TranslationResult.Error("Translation timed out. Check your connection and try again.")
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Translation failed for $wordKey -> $langCode", e)
            TranslationResult.Error(
                e.localizedMessage?.takeIf { it.isNotBlank() }
                    ?: "Could not reach the translation service. Please try again."
            )
        }
    }

    private fun parsePipeList(pipe: String): List<String> =
        if (pipe.isBlank()) emptyList() else pipe.split("|").map { it.trim() }.filter { it.isNotEmpty() }
}
