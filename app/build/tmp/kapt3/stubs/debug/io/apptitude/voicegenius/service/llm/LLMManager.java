package io.apptitude.voicegenius.service.llm;

import io.apptitude.voicegenius.data.model.LLMMessage;
import io.apptitude.voicegenius.data.repository.SettingsRepository;
import kotlinx.coroutines.flow.Flow;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0001\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\"\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0096@\u00a2\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u0001H\u0082@\u00a2\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\tH\u0096@\u00a2\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\u0015H\u0096@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lio/apptitude/voicegenius/service/llm/LLMManager;", "Lio/apptitude/voicegenius/service/llm/LLMService;", "sidecarService", "onDeviceService", "settingsRepository", "Lio/apptitude/voicegenius/data/repository/SettingsRepository;", "(Lio/apptitude/voicegenius/service/llm/LLMService;Lio/apptitude/voicegenius/service/llm/LLMService;Lio/apptitude/voicegenius/data/repository/SettingsRepository;)V", "generate", "Lkotlinx/coroutines/flow/Flow;", "", "history", "", "Lio/apptitude/voicegenius/data/model/LLMMessage;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActiveService", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadModel", "", "path", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unload", "", "app_debug"})
public final class LLMManager implements io.apptitude.voicegenius.service.llm.LLMService {
    @org.jetbrains.annotations.NotNull()
    private final io.apptitude.voicegenius.service.llm.LLMService sidecarService = null;
    @org.jetbrains.annotations.NotNull()
    private final io.apptitude.voicegenius.service.llm.LLMService onDeviceService = null;
    @org.jetbrains.annotations.NotNull()
    private final io.apptitude.voicegenius.data.repository.SettingsRepository settingsRepository = null;
    
    @javax.inject.Inject()
    public LLMManager(@javax.inject.Named(value = "Sidecar")
    @org.jetbrains.annotations.NotNull()
    io.apptitude.voicegenius.service.llm.LLMService sidecarService, @javax.inject.Named(value = "OnDevice")
    @org.jetbrains.annotations.NotNull()
    io.apptitude.voicegenius.service.llm.LLMService onDeviceService, @org.jetbrains.annotations.NotNull()
    io.apptitude.voicegenius.data.repository.SettingsRepository settingsRepository) {
        super();
    }
    
    private final java.lang.Object getActiveService(kotlin.coroutines.Continuation<? super io.apptitude.voicegenius.service.llm.LLMService> $completion) {
        return null;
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
}