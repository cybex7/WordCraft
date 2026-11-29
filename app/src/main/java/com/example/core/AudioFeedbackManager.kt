package com.example.core

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.speech.tts.TextToSpeech
import android.util.Log
import java.util.Locale

private const val TAG = "AudioFeedbackManager"

class AudioFeedbackManager(context: Context) {

    private var tts: TextToSpeech? = null
    private var isTtsReady = false
    private var pendingWord: String? = null

    private val toneGenerator: ToneGenerator? = try {
        ToneGenerator(AudioManager.STREAM_MUSIC, 42)
    } catch (e: Exception) {
        Log.w(TAG, "ToneGenerator unavailable on this device", e)
        null
    }

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val result = tts?.setLanguage(Locale.US)
                if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    tts?.setLanguage(Locale.ENGLISH)
                }
                tts?.setSpeechRate(0.92f)
                isTtsReady = true
                pendingWord?.let { word ->
                    pendingWord = null
                    speakEnglish(word)
                }
            } else {
                Log.w(TAG, "TextToSpeech initialization failed with status=$status")
            }
        }
    }

    fun speakEnglish(word: String) {
        if (word.isBlank()) return
        if (!isTtsReady) {
            pendingWord = word
            return
        }
        try {
            tts?.speak(word.lowercase(Locale.US), TextToSpeech.QUEUE_FLUSH, null, "wordcraft_tts_$word")
        } catch (e: Exception) {
            Log.w(TAG, "TTS speak failed", e)
        }
    }

    fun playLetterSelect(stepIndex: Int, enabled: Boolean) {
        if (!enabled) return
        val tone = when (stepIndex % 7) {
            0 -> ToneGenerator.TONE_DTMF_1
            1 -> ToneGenerator.TONE_DTMF_2
            2 -> ToneGenerator.TONE_DTMF_3
            3 -> ToneGenerator.TONE_DTMF_5
            4 -> ToneGenerator.TONE_DTMF_6
            5 -> ToneGenerator.TONE_DTMF_8
            else -> ToneGenerator.TONE_DTMF_9
        }
        safePlayTone(tone, 55)
    }

    fun playWordFound(enabled: Boolean) {
        if (!enabled) return
        safePlayTone(ToneGenerator.TONE_PROP_ACK, 150)
    }

    fun playBonusWord(enabled: Boolean) {
        if (!enabled) return
        safePlayTone(ToneGenerator.TONE_PROP_BEEP2, 140)
    }

    fun playInvalidWord(enabled: Boolean) {
        if (!enabled) return
        safePlayTone(ToneGenerator.TONE_PROP_NACK, 90)
    }

    fun playLevelComplete(enabled: Boolean) {
        if (!enabled) return
        safePlayTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 260)
    }

    fun playShuffle(enabled: Boolean) {
        if (!enabled) return
        safePlayTone(ToneGenerator.TONE_PROP_BEEP, 45)
    }

    private fun safePlayTone(toneType: Int, durationMs: Int) {
        try {
            toneGenerator?.startTone(toneType, durationMs)
        } catch (e: Exception) {
            Log.w(TAG, "Unable to play tone", e)
        }
    }

    fun shutdown() {
        try {
            tts?.stop()
            tts?.shutdown()
            toneGenerator?.release()
        } catch (e: Exception) {
            Log.w(TAG, "Error releasing audio resources", e)
        }
    }
}
