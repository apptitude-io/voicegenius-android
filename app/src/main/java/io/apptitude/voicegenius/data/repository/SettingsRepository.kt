package io.apptitude.voicegenius.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

@Singleton
class SettingsRepository @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val BACKEND_KEY = stringPreferencesKey("backend")
    private val MODEL_PRESET_KEY = stringPreferencesKey("model_preset")

    val backend: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[BACKEND_KEY] ?: "Sidecar"
    }

    val modelPreset: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[MODEL_PRESET_KEY] ?: "TinyLlama"
    }

    suspend fun setBackend(backend: String) {
        context.dataStore.edit { preferences ->
            preferences[BACKEND_KEY] = backend
        }
    }

    suspend fun setModelPreset(preset: String) {
        context.dataStore.edit { preferences ->
            preferences[MODEL_PRESET_KEY] = preset
        }
    }
}
