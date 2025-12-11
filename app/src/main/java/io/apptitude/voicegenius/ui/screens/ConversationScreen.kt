package io.apptitude.voicegenius.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import io.apptitude.voicegenius.data.model.ConversationState
import io.apptitude.voicegenius.ui.components.GlowVisualizer
import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat
import androidx.compose.ui.platform.LocalContext

@Composable
fun ConversationScreen(
    onNavigateToSettings: () -> Unit,
    viewModel: ConversationViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val isListening = state is ConversationState.Listening

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black) // Premium dark background
    ) {
        // Center: Visualizer
        GlowVisualizer(
            amplitudeFlow = viewModel.amplitude,
            isListening = isListening,
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxSize()
        )

        // Top Right: Settings
        IconButton(
            onClick = onNavigateToSettings,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Settings,
                contentDescription = "Settings",
                tint = Color.White
            )
        }
        
        // Bottom: Status Indicator / Action Button
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 64.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = when (state) {
                    is ConversationState.Idle -> "Start"
                    is ConversationState.Listening -> "Listening..."
                    is ConversationState.Thinking -> "Thinking..."
                    is ConversationState.Speaking -> "Speaking..."
                    is ConversationState.Error -> "Error: ${(state as ConversationState.Error).message}"
                    else -> ""
                },
                color = Color.White.copy(alpha = 0.7f),
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            val context = LocalContext.current
            val permissionLauncher = rememberLauncherForActivityResult(
                ActivityResultContracts.RequestPermission()
            ) { isGranted: Boolean ->
                if (isGranted) {
                    viewModel.startListening()
                } else {
                    // TODO: Handle permission denied (show snackbar etc)
                }
            }

            Button(
                onClick = {
                    if (isListening) {
                        viewModel.stopListening()
                    } else {
                        if (ContextCompat.checkSelfPermission(
                                context,
                                Manifest.permission.RECORD_AUDIO
                            ) == PackageManager.PERMISSION_GRANTED
                        ) {
                            viewModel.startListening()
                        } else {
                            permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                        }
                    }
                },
                modifier = Modifier.size(80.dp),
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isListening) Color.Red else Color.White
                )
            ) {
                 // Inner Icon or Text if needed
            }
        }
    }
}
