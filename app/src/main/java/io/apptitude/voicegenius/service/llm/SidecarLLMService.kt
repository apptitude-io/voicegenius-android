package io.apptitude.voicegenius.service.llm

import android.os.Build
import io.apptitude.voicegenius.data.model.LLMMessage
import io.apptitude.voicegenius.data.model.SettingsDefaults
import io.apptitude.voicegenius.data.model.SidecarRequest
import io.apptitude.voicegenius.data.repository.ProfileRepository
import io.apptitude.voicegenius.data.remote.SidecarService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

@Singleton
class SidecarLLMService @Inject constructor(
    private val profileRepository: ProfileRepository
) : LLMService {

    private val service: SidecarService

    init {
        // "Magic IP" logic for Emulator vs. Localhost
        val baseUrl = if (Build.FINGERPRINT.contains("generic") || Build.MODEL.contains("sdk_gphone")) {
            "http://10.0.2.2:8080/"
        } else {
            "http://localhost:8080/"
        }

        val client = OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY })
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .build()

        val retrofit = Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        
        service = retrofit.create(SidecarService::class.java)
        Timber.d("SidecarLLMService initialized with URL: $baseUrl")
    }

    override suspend fun loadModel(path: String?): Boolean {
        // No-op for remote service
        return true
    }

    override suspend fun generate(history: List<LLMMessage>): Flow<String> = flow {
        try {
            // Fetch User Profile
            val profile = profileRepository.getProfile()
            val profileContext = """
                
                ## User Context
                Name: ${profile.first_name} ${profile.last_name}
                Member ID: ${profile.member_id}
                Plan ID: ${profile.plan_id}
                Group ID: ${profile.group_id}
                ER Visit Copay: ${profile.er_visit_copay}
                Max Out-of-Pocket: ${profile.max_out_of_pocket}
            """.trimIndent()

            // Extract system prompt from history if present, otherwise use default
            val baseSystemPrompt = history.find { it.role == "system" }?.content 
                ?: SettingsDefaults.systemPrompt
            
            // Allow override but append profile context
            val finalSystemPrompt = baseSystemPrompt + profileContext
                
            // Extract user prompt (last user message)
            val prompt = history.lastOrNull { it.role == "user" }?.content ?: ""
            
            val response = service.chat(SidecarRequest(prompt = prompt, system_prompt = finalSystemPrompt))
            emit(response.response)
        } catch (e: Exception) {
            Timber.e(e, "Sidecar generation failed")
            emit("Error: ${e.message}")
        }
    }

    override suspend fun unload() {
        // No-op
    }
}
