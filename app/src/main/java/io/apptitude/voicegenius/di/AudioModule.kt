package io.apptitude.voicegenius.di

import android.content.Context
import io.apptitude.voicegenius.service.audio.AudioCaptureService
import io.apptitude.voicegenius.service.audio.SpeechRecognizerClient
import io.apptitude.voicegenius.service.audio.SpeechSynthesizer
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AudioModule {

    @Provides
    @Singleton
    fun provideAudioCaptureService(): AudioCaptureService {
        return AudioCaptureService()
    }

    @Provides
    @Singleton
    fun provideSpeechSynthesizer(@ApplicationContext context: Context): SpeechSynthesizer {
        return SpeechSynthesizer(context)
    }

    @Provides
    @Singleton
    fun provideSpeechRecognizerClient(@ApplicationContext context: Context): SpeechRecognizerClient {
        return SpeechRecognizerClient(context)
    }
}
