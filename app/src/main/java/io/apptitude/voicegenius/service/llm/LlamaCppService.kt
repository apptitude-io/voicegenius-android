package io.apptitude.voicegenius.service.llm

import io.apptitude.voicegenius.data.model.LLMMessage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LlamaCppService @Inject constructor() : LLMService {

    private var isModelLoaded = false

    companion object {
        init {
            System.loadLibrary("voicegenius-native")
        }
    }

    // External Native Definitions
    private external fun loadModelNative(path: String): Boolean
    private external fun unloadNative()
    private external fun generateNative(prompt: String, callback: Any)

    // Interface for JNI Callback
    interface GenerationCallback {
        fun onToken(token: String)
    }

    override suspend fun loadModel(path: String?): Boolean = withContext(Dispatchers.IO) {
        if (path == null) {
            Timber.e("Model path is null")
            return@withContext false
        }
        // In real app, check file existence
        isModelLoaded = loadModelNative(path)
        return@withContext isModelLoaded
    }

    override suspend fun generate(history: List<LLMMessage>): Flow<String> = callbackFlow {
        if (!isModelLoaded) {
            close(IllegalStateException("Model not loaded"))
            return@callbackFlow
        }

        val prompt = history.lastOrNull()?.content ?: "" 
        // Note: Real llama.cpp needs full chat template history formatting. 
        // For V1 simulation/testing, sending just the last message is sufficient to test the pipe.

        val callback = object : GenerationCallback {
            override fun onToken(token: String) {
                trySend(token)
            }
        }

        // Native call blocks, so we run it. 
        // Since callbackFlow block is suspendable, we should be careful not to block the collector if we didn't launch.
        // But here we want to produce.
        
        withContext(Dispatchers.IO) {
             try {
                generateNative(prompt, callback)
                close() // Close channel when native returns (generation done)
            } catch (e: Exception) {
                close(e)
            }
        }
        
        awaitClose { 
            // Handle cancellation if needed (e.g., interrupt native)
        }
    }

    override suspend fun unload() {
        unloadNative()
        isModelLoaded = false
    }
}
