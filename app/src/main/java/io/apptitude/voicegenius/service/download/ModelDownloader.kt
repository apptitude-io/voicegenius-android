package io.apptitude.voicegenius.service.download

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import timber.log.Timber
import java.io.File
import java.io.FileOutputStream
import java.net.URL

@HiltWorker
class ModelDownloader @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
        val modelUrl = inputData.getString("url") ?: return@withContext Result.failure()
        val filename = inputData.getString("filename") ?: "model.gguf"
        
        val destinationFile = File(applicationContext.getExternalFilesDir(null), filename)

        if (destinationFile.exists()) {
            // TODO: Add checksum verification here
            Timber.d("Model already exists at ${destinationFile.absolutePath}")
            return@withContext Result.success()
        }

        try {
            Timber.d("Starting download from $modelUrl")
            URL(modelUrl).openStream().use { input ->
                FileOutputStream(destinationFile).use { output ->
                    input.copyTo(output)
                }
            }
            Timber.d("Download complete: ${destinationFile.absolutePath}")
            Result.success()
        } catch (e: Exception) {
            Timber.e(e, "Download failed")
            Result.retry()
        }
    }
}
