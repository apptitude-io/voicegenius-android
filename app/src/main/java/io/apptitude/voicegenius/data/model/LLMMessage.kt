package io.apptitude.voicegenius.data.model

import kotlinx.serialization.Serializable

@Serializable
data class LLMMessage(
    val role: String, // "user", "assistant", "system"
    val content: String
)

@Serializable
data class CompletionRequest(
    val messages: List<LLMMessage>,
    val temperature: Float = 0.7f,
    val max_tokens: Int = 256
)

@Serializable
data class CompletionResponse(
    val content: String
)

@Serializable
data class SidecarRequest(
    val prompt: String,
    val system_prompt: String? = null
)

@Serializable
data class SidecarResponse(
    val response: String
)
