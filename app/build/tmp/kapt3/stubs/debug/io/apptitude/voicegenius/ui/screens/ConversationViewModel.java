package io.apptitude.voicegenius.ui.screens;

import androidx.lifecycle.ViewModel;
import io.apptitude.voicegenius.data.model.ConversationState;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import io.apptitude.voicegenius.service.llm.LLMManager;
import io.apptitude.voicegenius.data.model.LLMMessage;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\u0013\u001a\u00020\u0014H\u0014J\u0006\u0010\u0015\u001a\u00020\u0014J\u0006\u0010\u0016\u001a\u00020\u0014R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010\u00a8\u0006\u0017"}, d2 = {"Lio/apptitude/voicegenius/ui/screens/ConversationViewModel;", "Landroidx/lifecycle/ViewModel;", "speechClient", "Lio/apptitude/voicegenius/service/audio/SpeechRecognizerClient;", "llmManager", "Lio/apptitude/voicegenius/service/llm/LLMManager;", "speechSynthesizer", "Lio/apptitude/voicegenius/service/audio/SpeechSynthesizer;", "(Lio/apptitude/voicegenius/service/audio/SpeechRecognizerClient;Lio/apptitude/voicegenius/service/llm/LLMManager;Lio/apptitude/voicegenius/service/audio/SpeechSynthesizer;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lio/apptitude/voicegenius/data/model/ConversationState;", "amplitude", "Lkotlinx/coroutines/flow/StateFlow;", "", "getAmplitude", "()Lkotlinx/coroutines/flow/StateFlow;", "state", "getState", "onCleared", "", "startListening", "stopListening", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ConversationViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final io.apptitude.voicegenius.service.audio.SpeechRecognizerClient speechClient = null;
    @org.jetbrains.annotations.NotNull()
    private final io.apptitude.voicegenius.service.llm.LLMManager llmManager = null;
    @org.jetbrains.annotations.NotNull()
    private final io.apptitude.voicegenius.service.audio.SpeechSynthesizer speechSynthesizer = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<io.apptitude.voicegenius.data.model.ConversationState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<io.apptitude.voicegenius.data.model.ConversationState> state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Float> amplitude = null;
    
    @javax.inject.Inject()
    public ConversationViewModel(@org.jetbrains.annotations.NotNull()
    io.apptitude.voicegenius.service.audio.SpeechRecognizerClient speechClient, @org.jetbrains.annotations.NotNull()
    io.apptitude.voicegenius.service.llm.LLMManager llmManager, @org.jetbrains.annotations.NotNull()
    io.apptitude.voicegenius.service.audio.SpeechSynthesizer speechSynthesizer) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<io.apptitude.voicegenius.data.model.ConversationState> getState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Float> getAmplitude() {
        return null;
    }
    
    public final void startListening() {
    }
    
    public final void stopListening() {
    }
    
    @java.lang.Override()
    protected void onCleared() {
    }
}