package io.apptitude.voicegenius.service.llm

import io.apptitude.voicegenius.data.model.LLMMessage
import kotlinx.coroutines.flow.Flow

interface LLMService {
    /**
     * Loads the model from the specified path.
     * @param path Absolute path to the .gguf model file, or null for remote services.
     */
    suspend fun loadModel(path: String?): Boolean

    /**
     * Generates a response based on the conversation history.
     * Returns a Flow to support streaming (even if the backend isn't streaming yet, the UI expects it).
     */
    suspend fun generate(history: List<LLMMessage>): Flow<String>

    /**
     * Unloads the model to free up memory (Crucial for mobile).
     */
    suspend fun unload()
}
