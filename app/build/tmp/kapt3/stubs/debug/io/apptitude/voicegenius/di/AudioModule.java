package io.apptitude.voicegenius.di;

import android.content.Context;
import io.apptitude.voicegenius.service.audio.AudioCaptureService;
import io.apptitude.voicegenius.service.audio.SpeechRecognizerClient;
import io.apptitude.voicegenius.service.audio.SpeechSynthesizer;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;
import javax.inject.Singleton;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\u0012\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\bH\u0007J\u0012\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u0007\u001a\u00020\bH\u0007\u00a8\u0006\u000b"}, d2 = {"Lio/apptitude/voicegenius/di/AudioModule;", "", "()V", "provideAudioCaptureService", "Lio/apptitude/voicegenius/service/audio/AudioCaptureService;", "provideSpeechRecognizerClient", "Lio/apptitude/voicegenius/service/audio/SpeechRecognizerClient;", "context", "Landroid/content/Context;", "provideSpeechSynthesizer", "Lio/apptitude/voicegenius/service/audio/SpeechSynthesizer;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class AudioModule {
    @org.jetbrains.annotations.NotNull()
    public static final io.apptitude.voicegenius.di.AudioModule INSTANCE = null;
    
    private AudioModule() {
        super();
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final io.apptitude.voicegenius.service.audio.AudioCaptureService provideAudioCaptureService() {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final io.apptitude.voicegenius.service.audio.SpeechSynthesizer provideSpeechSynthesizer(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final io.apptitude.voicegenius.service.audio.SpeechRecognizerClient provideSpeechRecognizerClient(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
}