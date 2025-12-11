package io.apptitude.voicegenius.service.llm;

import io.apptitude.voicegenius.data.model.LLMMessage;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import timber.log.Timber;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\"\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u0019\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0082 J\u0018\u0010\u0011\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0096@\u00a2\u0006\u0002\u0010\u0013J\u0011\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0007H\u0082 J\u000e\u0010\u0015\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u0016J\t\u0010\u0017\u001a\u00020\rH\u0082 R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2 = {"Lio/apptitude/voicegenius/service/llm/LlamaCppService;", "Lio/apptitude/voicegenius/service/llm/LLMService;", "()V", "isModelLoaded", "", "generate", "Lkotlinx/coroutines/flow/Flow;", "", "history", "", "Lio/apptitude/voicegenius/data/model/LLMMessage;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateNative", "", "prompt", "callback", "", "loadModel", "path", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadModelNative", "unload", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unloadNative", "Companion", "GenerationCallback", "app_debug"})
public final class LlamaCppService implements io.apptitude.voicegenius.service.llm.LLMService {
    private boolean isModelLoaded = false;
    @org.jetbrains.annotations.NotNull()
    public static final io.apptitude.voicegenius.service.llm.LlamaCppService.Companion Companion = null;
    
    @javax.inject.Inject()
    public LlamaCppService() {
        super();
    }
    
    private final native boolean loadModelNative(java.lang.String path) {
        return false;
    }
    
    private final native void unloadNative() {
    }
    
    private final native void generateNative(java.lang.String prompt, java.lang.Object callback) {
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object loadModel(@org.jetbrains.annotations.Nullable()
    java.lang.String path, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object generate(@org.jetbrains.annotations.NotNull()
    java.util.List<io.apptitude.voicegenius.data.model.LLMMessage> history, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<java.lang.String>> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object unload(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lio/apptitude/voicegenius/service/llm/LlamaCppService$Companion;", "", "()V", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u00a8\u0006\u0006"}, d2 = {"Lio/apptitude/voicegenius/service/llm/LlamaCppService$GenerationCallback;", "", "onToken", "", "token", "", "app_debug"})
    public static abstract interface GenerationCallback {
        
        public abstract void onToken(@org.jetbrains.annotations.NotNull()
        java.lang.String token);
    }
}