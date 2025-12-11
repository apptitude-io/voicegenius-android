package io.apptitude.voicegenius.service.llm

import io.apptitude.voicegenius.data.model.LLMMessage
import io.apptitude.voicegenius.data.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Named
import javax.inject.Singleton

@Singleton
class LLMManager @Inject constructor(
    @Named("Sidecar") private val sidecarService: LLMService,
    @Named("OnDevice") private val onDeviceService: LLMService,
    private val settingsRepository: SettingsRepository
) : LLMService {

    private suspend fun getActiveService(): LLMService {
        val backend = settingsRepository.backend.first() // Get current value
        return if (backend == "Sidecar") sidecarService else onDeviceService
    }

    override suspend fun loadModel(path: String?): Boolean {
        return getActiveService().loadModel(path)
    }

    override suspend fun generate(history: List<LLMMessage>): Flow<String> {
        return getActiveService().generate(history)
    }

    override suspend fun unload() {
        // Unload both to be safe or just the active one
        sidecarService.unload()
        onDeviceService.unload()
    }
}
