package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.LanguageOption
import com.example.data.model.SupportedLanguages
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.wordCraftDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "wordcraft_preferences"
)

data class UserPreferences(
    val onboardingCompleted: Boolean = false,
    val nativeLanguageCode: String = "fa",
    val soundEnabled: Boolean = true,
    val hapticsEnabled: Boolean = true,
    val sparksBalance: Int = 120,
    val lastPlayedLevel: Int = 1
) {
    val nativeLanguage: LanguageOption
        get() = SupportedLanguages.byCode(nativeLanguageCode)
}

class UserPreferencesStore(private val context: Context) {

    private object Keys {
        val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
        val NATIVE_LANGUAGE_CODE = stringPreferencesKey("native_language_code")
        val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
        val HAPTICS_ENABLED = booleanPreferencesKey("haptics_enabled")
        val SPARKS_BALANCE = intPreferencesKey("sparks_balance")
        val LAST_PLAYED_LEVEL = intPreferencesKey("last_played_level")
    }

    val preferencesFlow: Flow<UserPreferences> = context.wordCraftDataStore.data.map { prefs ->
        UserPreferences(
            onboardingCompleted = prefs[Keys.ONBOARDING_COMPLETED] ?: false,
            nativeLanguageCode = prefs[Keys.NATIVE_LANGUAGE_CODE] ?: "fa",
            soundEnabled = prefs[Keys.SOUND_ENABLED] ?: true,
            hapticsEnabled = prefs[Keys.HAPTICS_ENABLED] ?: true,
            sparksBalance = prefs[Keys.SPARKS_BALANCE] ?: 120,
            lastPlayedLevel = prefs[Keys.LAST_PLAYED_LEVEL] ?: 1
        )
    }

    suspend fun completeOnboarding(languageCode: String) {
        context.wordCraftDataStore.edit { prefs ->
            prefs[Keys.NATIVE_LANGUAGE_CODE] = languageCode
            prefs[Keys.ONBOARDING_COMPLETED] = true
        }
    }

    suspend fun setNativeLanguage(languageCode: String) {
        context.wordCraftDataStore.edit { prefs ->
            prefs[Keys.NATIVE_LANGUAGE_CODE] = languageCode
        }
    }

    suspend fun setSoundEnabled(enabled: Boolean) {
        context.wordCraftDataStore.edit { prefs ->
            prefs[Keys.SOUND_ENABLED] = enabled
        }
    }

    suspend fun setHapticsEnabled(enabled: Boolean) {
        context.wordCraftDataStore.edit { prefs ->
            prefs[Keys.HAPTICS_ENABLED] = enabled
        }
    }

    suspend fun adjustSparks(delta: Int) {
        context.wordCraftDataStore.edit { prefs ->
            val current = prefs[Keys.SPARKS_BALANCE] ?: 120
            prefs[Keys.SPARKS_BALANCE] = (current + delta).coerceAtLeast(0)
        }
    }

    suspend fun setLastPlayedLevel(levelNumber: Int) {
        context.wordCraftDataStore.edit { prefs ->
            prefs[Keys.LAST_PLAYED_LEVEL] = levelNumber
        }
    }
}
