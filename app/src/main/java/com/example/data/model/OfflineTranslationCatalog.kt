package com.example.data.model

data class OfflineTranslationEntry(
    val translatedWord: String,
    val translatedDefinition: String,
    val translatedSynonyms: List<String>,
    val translatedAntonyms: List<String>
)

object OfflineTranslationCatalog {

    val supportedLanguageCodes: Set<String> = setOf("fa", "ar", "es")

    fun hasOfflinePack(languageCode: String): Boolean =
        languageCode.lowercase() in supportedLanguageCodes

    fun get(word: String, language: LanguageOption): TranslatedWordData? {
        val key = word.uppercase()
        val entry = when (language.code.lowercase()) {
            "fa" -> PersianTranslations.entries[key]
            "ar" -> ArabicTranslations.entries[key]
            "es" -> SpanishTranslations.entries[key]
            else -> null
        } ?: return null

        return TranslatedWordData(
            word = key,
            languageCode = language.code.lowercase(),
            languageName = language.englishName,
            isRtl = language.isRtl,
            translatedWord = entry.translatedWord,
            translatedDefinition = entry.translatedDefinition,
            translatedSynonyms = entry.translatedSynonyms,
            translatedAntonyms = entry.translatedAntonyms
        )
    }
}
