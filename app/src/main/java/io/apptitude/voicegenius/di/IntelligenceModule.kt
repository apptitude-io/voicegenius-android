package io.apptitude.voicegenius.di

import io.apptitude.voicegenius.service.llm.LLMService
import io.apptitude.voicegenius.service.llm.LlamaCppService
import io.apptitude.voicegenius.service.llm.SidecarLLMService
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class IntelligenceModule {

    @Binds
    @Named("Sidecar")
    @Singleton
    abstract fun bindSidecarService(impl: SidecarLLMService): LLMService

    @Binds
    @Named("OnDevice")
    @Singleton
    abstract fun bindLlamaCppService(impl: LlamaCppService): LLMService
}

@Module
@InstallIn(SingletonComponent::class)
object IntelligenceProviderModule {
    // Strategy pattern: We'll inject Map<String, LLMService> or simply inject both into the ViewModel
    // For simplicity here, we rely on the specific Bindings above.
}
