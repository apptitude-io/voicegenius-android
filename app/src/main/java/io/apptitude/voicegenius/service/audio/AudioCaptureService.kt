package io.apptitude.voicegenius.service.audio

import android.annotation.SuppressLint
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.withContext
import timber.log.Timber
import java.nio.ByteBuffer
import java.nio.ByteOrder
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.sqrt

@Singleton
class AudioCaptureService @Inject constructor() {

    private val _amplitude = MutableStateFlow(0f)
    val amplitude: Flow<Float> = _amplitude.asStateFlow()

    private val _voiceActivity = MutableStateFlow(false)
    val voiceActivity: Flow<Boolean> = _voiceActivity.asStateFlow()

    private val SAMPLE_RATE = 16000
    private val CHANNEL_CONFIG = AudioFormat.CHANNEL_IN_MONO
    private val AUDIO_FORMAT = AudioFormat.ENCODING_PCM_16BIT
    private val BUFFER_SIZE = AudioRecord.getMinBufferSize(SAMPLE_RATE, CHANNEL_CONFIG, AUDIO_FORMAT) * 2

    // Simple VAD constants
    private val SILENCE_THRESHOLD_RMS = 200f // Tunable
    private val SILENCE_DURATION_MS = 1200L
    private var lastSpeechTimestamp = 0L

    private var audioRecord: AudioRecord? = null
    private var isRecording = false

    @SuppressLint("MissingPermission")
    suspend fun startCapture() = withContext(Dispatchers.IO) {
        if (isRecording) return@withContext

        try {
            audioRecord = AudioRecord(
                MediaRecorder.AudioSource.MIC,
                SAMPLE_RATE,
                CHANNEL_CONFIG,
                AUDIO_FORMAT,
                BUFFER_SIZE
            )

            if (audioRecord?.state != AudioRecord.STATE_INITIALIZED) {
                Timber.e("AudioRecord not initialized")
                return@withContext
            }

            audioRecord?.startRecording()
            isRecording = true
            Timber.d("Audio recording started")

            val buffer = ShortArray(BUFFER_SIZE)

            while (isActive && isRecording) {
                val readResult = audioRecord?.read(buffer, 0, BUFFER_SIZE) ?: 0
                if (readResult > 0) {
                    val floatArray = FloatArray(readResult)
                    var sumSquare = 0.0
                    for (i in 0 until readResult) {
                        floatArray[i] = buffer[i].toFloat()
                        sumSquare += buffer[i] * buffer[i]
                    }
                    val rms = sqrt(sumSquare / readResult).toFloat()
                    _amplitude.value = rms

                    // Simple VAD Logic
                    if (rms > SILENCE_THRESHOLD_RMS) {
                        lastSpeechTimestamp = System.currentTimeMillis()
                        _voiceActivity.value = true
                    } else {
                        if (System.currentTimeMillis() - lastSpeechTimestamp > SILENCE_DURATION_MS) {
                            _voiceActivity.value = false
                        }
                    }
                    
                    // TODO: Feed this buffer to STT or Vosk if using offline
                }
            }
        } catch (e: Exception) {
            Timber.e(e, "Error during audio capture")
        } finally {
            stopCapture()
        }
    }

    fun stopCapture() {
        isRecording = false
        try {
            audioRecord?.stop()
            audioRecord?.release()
        } catch (e: Exception) {
            Timber.e(e, "Error stopping audio capture")
        } finally {
            audioRecord = null
            _amplitude.value = 0f
            _voiceActivity.value = false
            Timber.d("Audio recording stopped")
        }
    }
}
