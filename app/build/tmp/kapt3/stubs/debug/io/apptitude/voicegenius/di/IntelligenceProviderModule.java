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
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lio/apptitude/voicegenius/di/IntelligenceProviderModule;", "", "()V", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class IntelligenceProviderModule {
    @org.jetbrains.annotations.NotNull()
    public static final io.apptitude.voicegenius.di.IntelligenceProviderModule INSTANCE = null;
    
    private IntelligenceProviderModule() {
        super();
    }
}