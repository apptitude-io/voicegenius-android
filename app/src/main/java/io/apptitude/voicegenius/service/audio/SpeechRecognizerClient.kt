package io.apptitude.voicegenius.service.audio

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SpeechRecognizerClient @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private var speechRecognizer: SpeechRecognizer? = null
    
    // Emissions: Partial or Final text
    private val _spokenText = Channel<String>(Channel.BUFFERED)
    val spokenText: Flow<String> = _spokenText.receiveAsFlow()
    
    // Emissions: Error codes
    private val _errors = Channel<Int>(Channel.BUFFERED)
    val errors: Flow<Int> = _errors.receiveAsFlow()

    private val _isListening = Channel<Boolean>(Channel.CONFLATED)
    val isListening: Flow<Boolean> = _isListening.receiveAsFlow()

    private val _amplitude = Channel<Float>(Channel.CONFLATED)
    val amplitude: Flow<Float> = _amplitude.receiveAsFlow()

    private val mainScope = MainScope()

    fun startListening() {
        mainScope.launch(kotlinx.coroutines.Dispatchers.Main) {
            if (speechRecognizer == null) {
                if (SpeechRecognizer.isRecognitionAvailable(context)) {
                    speechRecognizer = SpeechRecognizer.createSpeechRecognizer(context)
                    speechRecognizer?.setRecognitionListener(listener)
                } else {
                    Timber.e("SpeechRecognizer not available")
                    return@launch
                }
            }

            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, "en-US")
                putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
                putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
                // Relaxed timings for emulator
                putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS, 5000L)
                putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_POSSIBLY_COMPLETE_SILENCE_LENGTH_MILLIS, 5000L)
                putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_MINIMUM_LENGTH_MILLIS, 1500L)
            }
            
            try {
                speechRecognizer?.startListening(intent)
                _isListening.trySend(true)
            } catch (e: Exception) {
                Timber.e(e, "Failed to start listening")
            }
        }
    }

    fun stopListening() {
        mainScope.launch(kotlinx.coroutines.Dispatchers.Main) {
            speechRecognizer?.stopListening()
            _isListening.trySend(false)
        }
    }
    
    fun cleanup() {
        mainScope.launch(kotlinx.coroutines.Dispatchers.Main) {
            speechRecognizer?.destroy()
            speechRecognizer = null
        }
    }

    private val listener = object : RecognitionListener {
        override fun onReadyForSpeech(params: Bundle?) { Timber.d("STT Ready") }
        override fun onBeginningOfSpeech() { Timber.d("STT Beginning of speech") }
        override fun onRmsChanged(rmsdB: Float) {
            _amplitude.trySend(rmsdB)
        }
        override fun onBufferReceived(buffer: ByteArray?) {}
        override fun onEndOfSpeech() { 
            Timber.d("STT End of speech") 
            _isListening.trySend(false)
        }

        override fun onError(error: Int) {
            Timber.e("STT Error: $error")
            _errors.trySend(error)
            _isListening.trySend(false)
            // Error handling logic (restart? ignore?)
        }

        override fun onResults(results: Bundle?) {
            val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
            val text = matches?.firstOrNull()
            if (!text.isNullOrBlank()) {
                Timber.d("STT Result: $text")
                _spokenText.trySend(text)
            }
        }

        override fun onPartialResults(partialResults: Bundle?) {
            // Optional: Handle partials if we want real-time feedback
        }

        override fun onEvent(eventType: Int, params: Bundle?) {}
    }
}
