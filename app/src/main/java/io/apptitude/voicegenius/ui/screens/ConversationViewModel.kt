package io.apptitude.voicegenius.ui.screens

import androidx.lifecycle.ViewModel
import io.apptitude.voicegenius.data.model.ConversationState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.collect
import io.apptitude.voicegenius.service.llm.LLMManager
import io.apptitude.voicegenius.data.model.LLMMessage
import javax.inject.Inject
import kotlinx.coroutines.delay

@HiltViewModel
class ConversationViewModel @Inject constructor(
    private val speechClient: io.apptitude.voicegenius.service.audio.SpeechRecognizerClient,
    private val llmManager: LLMManager,
    private val speechSynthesizer: io.apptitude.voicegenius.service.audio.SpeechSynthesizer
) : ViewModel() {

    private val _state = MutableStateFlow<ConversationState>(ConversationState.Idle)
    val state: StateFlow<ConversationState> = _state

    // Use amplitude from client, defaulting to 0f
    val amplitude: StateFlow<Float> = speechClient.amplitude
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0f)

    init {
        // Observe client listening state to update UI state if needed
        viewModelScope.launch {
            speechClient.isListening.collect { listening ->
                if (listening) {
                    _state.value = ConversationState.Listening
                } else {
                    // Only go to Idle if we were Listening.
                    // If we are Thinking/Speaking, don't reset blindly unless appropriate.
                    // For now, simple transition:
                    if (_state.value is ConversationState.Listening) {
                         _state.value = ConversationState.Idle 
                    }
                }
            }
        }

        // Observe spoken text
        viewModelScope.launch {
            speechClient.spokenText.collect { text ->
                _state.value = ConversationState.Thinking
                
                try {
                    // Create message history (just one message for now)
                    val history = listOf(LLMMessage(role = "user", content = text))
                    
                    // Call LLM
                    // Note: Ensure model is loaded or handle error
                    val sb = StringBuilder()
                    llmManager.generate(history).collect { token ->
                        sb.append(token)
                        // TODO: Stream result to UI if State supported it
                    }
                    
                    val responseText = sb.toString()
                    if (responseText.isNotBlank()) {
                         speechSynthesizer.speak(responseText)
                         // State update handled by isSpeaking collector
                    } else {
                         _state.value = ConversationState.Idle
                    }
                    
                } catch (e: Exception) {
                    _state.value = ConversationState.Error("LLM Error: ${e.message}")
                }
            }
        }

        // Observe errors
        viewModelScope.launch {
            speechClient.errors.collect { errorCode ->
                val errorMessage = when (errorCode) {
                    android.speech.SpeechRecognizer.ERROR_AUDIO -> "Audio recording error"
                    android.speech.SpeechRecognizer.ERROR_CLIENT -> "Client side error"
                    android.speech.SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> "Insufficient permissions"
                    android.speech.SpeechRecognizer.ERROR_NETWORK -> "Network error"
                    android.speech.SpeechRecognizer.ERROR_NETWORK_TIMEOUT -> "Network timeout"
                    android.speech.SpeechRecognizer.ERROR_NO_MATCH -> "No match found"
                    android.speech.SpeechRecognizer.ERROR_RECOGNIZER_BUSY -> "Recognizer busy"
                    android.speech.SpeechRecognizer.ERROR_SERVER -> "Server error"
                    android.speech.SpeechRecognizer.ERROR_SPEECH_TIMEOUT -> "No speech input"
                    else -> "Unknown error $errorCode"
                }
                _state.value = ConversationState.Error(errorMessage)
            }
        }

        // Observe TTS state
        viewModelScope.launch {
            speechSynthesizer.isSpeaking.collect { speaking ->
                if (speaking) {
                    _state.value = ConversationState.Speaking
                } else {
                    if (_state.value is ConversationState.Speaking) {
                        // Continuous Conversation:
                        // After speaking is done, wait a bit then start listening again.
                        delay(1000) // 1 second pause to clear audio buffers and let user breathe
                        startListening()
                    }
                }
            }
        }
    }

    fun startListening() {
        speechClient.startListening()
    }

    fun stopListening() {
        speechClient.stopListening()
    }

    override fun onCleared() {
        super.onCleared()
        speechClient.cleanup()
    }
}
