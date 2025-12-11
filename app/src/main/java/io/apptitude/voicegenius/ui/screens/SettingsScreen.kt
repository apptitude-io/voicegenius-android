package io.apptitude.voicegenius.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import io.apptitude.voicegenius.data.repository.SettingsRepository
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    // We can inject SettingsRepository directly or via VM. 
    // For simple settings, repository injection in Composable or a SettingsViewModel is fine.
    // Let's assume we create a simple SettingsViewModel or pass generic params.
    // For now, let's create a SettingsViewModel inline or separate. We'll skip VM for brevity and just use placeholder.
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Text("Backend Selection", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            
            // TODO: Connect to DataStore via ViewModel
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Use Sidecar (Emulator)")
                Switch(checked = true, onCheckedChange = { })
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text("Model Preset", style = MaterialTheme.typography.titleMedium)
            // Dropdown or Radio buttons for TinyLlama vs Qwen
        }
    }
}
