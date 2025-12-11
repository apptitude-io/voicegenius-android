package io.apptitude.voicegenius.service.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import timber.log.Timber
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SpeechSynthesizer @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private var tts: TextToSpeech? = null
    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking = _isSpeaking.asStateFlow()

    private var isInitialized = false

    init {
        tts = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val result = tts?.setLanguage(Locale.US)
                if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    Timber.e("TTS Language not supported")
                } else {
                    isInitialized = true
                    configureVoice()
                }
            } else {
                Timber.e("TTS Initialization failed")
            }
        }

        tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {
                _isSpeaking.value = true
            }

            override fun onDone(utteranceId: String?) {
                _isSpeaking.value = false
            }

            override fun onError(utteranceId: String?) {
                _isSpeaking.value = false
                Timber.e("TTS Error: $utteranceId")
            }
        })
    }

    private fun configureVoice() {
        // Here we could select a specific voice if available
        // tts?.voice = ...
        tts?.setPitch(1.0f)
        tts?.setSpeechRate(1.0f)
    }

    fun speak(text: String) {
        if (!isInitialized) {
            Timber.w("TTS not initialized yet")
            return
        }
        val params = android.os.Bundle()
        params.putString(TextToSpeech.Engine.KEY_PARAM_UTTERANCE_ID, "message_id")
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, params, "message_id")
    }

    fun stop() {
        tts?.stop()
        _isSpeaking.value = false
    }

    fun cleanup() {
        tts?.shutdown()
    }
}
