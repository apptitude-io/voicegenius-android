package io.apptitude.voicegenius.di;

import io.apptitude.voicegenius.service.llm.LLMService;
import io.apptitude.voicegenius.service.llm.LlamaCppService;
import io.apptitude.voicegenius.service.llm.SidecarLLMService;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;
import javax.inject.Named;
import javax.inject.Singleton;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\'J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\bH\'\u00a8\u0006\t"}, d2 = {"Lio/apptitude/voicegenius/di/IntelligenceModule;", "", "()V", "bindLlamaCppService", "Lio/apptitude/voicegenius/service/llm/LLMService;", "impl", "Lio/apptitude/voicegenius/service/llm/LlamaCppService;", "bindSidecarService", "Lio/apptitude/voicegenius/service/llm/SidecarLLMService;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public abstract class IntelligenceModule {
    
    public IntelligenceModule() {
        super();
    }
    
    @dagger.Binds()
    @javax.inject.Named(value = "Sidecar")
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract io.apptitude.voicegenius.service.llm.LLMService bindSidecarService(@org.jetbrains.annotations.NotNull()
    io.apptitude.voicegenius.service.llm.SidecarLLMService impl);
    
    @dagger.Binds()
    @javax.inject.Named(value = "OnDevice")
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract io.apptitude.voicegenius.service.llm.LLMService bindLlamaCppService(@org.jetbrains.annotations.NotNull()
    io.apptitude.voicegenius.service.llm.LlamaCppService impl);
}