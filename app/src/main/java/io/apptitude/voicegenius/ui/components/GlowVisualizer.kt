package io.apptitude.voicegenius.ui.components

import androidx.compose.animation.core.InfiniteRepeatableSpec
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlin.math.min

@Composable
fun GlowVisualizer(
    amplitudeFlow: Flow<Float>,
    modifier: Modifier = Modifier,
    isListening: Boolean
) {
    val amplitude by amplitudeFlow.collectAsState(initial = 0f)
    
    val infiniteTransition = rememberInfiniteTransition(label = "breathing")
    val idleScale by infiniteTransition.animateFloat(
        initialValue = 0.8f,
        targetValue = 1.0f,
        animationSpec = InfiniteRepeatableSpec(
            animation = tween(2000),
            repeatMode = RepeatMode.Reverse
        ),
        label = "idle_scale"
    )

    Canvas(modifier = modifier) {
        val center = Offset(size.width / 2, size.height / 2)
        val maxRadius = min(size.width, size.height) / 2
        
        // Dynamic radius based on amplitude (logarithmic scaling for better visuals)
        // Amplitude is typically 0..32767 for PCM 16bit, but we normalize it 0..1 eventually
        // For now, let's assume amplitude coming in is Raw RMS ~0-5000 range.
        val normalizedAmp = (amplitude / 2000f).coerceIn(0f, 1f)
        
        val baseRadius = maxRadius * 0.3f
        val animatedRadius = if (isListening) {
             baseRadius + (maxRadius - baseRadius) * normalizedAmp
        } else {
            baseRadius * idleScale
        }

        // Draw Glow
        val colors = listOf(
            Color(0xFF00C6FF), // Cyan
            Color(0xFF0072FF)  // Blue
        )
        
        drawCircle(
            brush = Brush.radialGradient(
                colors = colors,
                center = center,
                radius = animatedRadius * 1.5f
            ),
            center = center,
            radius = animatedRadius,
            alpha = 0.6f
        )
        
        // Draw Core
        drawCircle(
            color = Color.White,
            center = center,
            radius = baseRadius * 0.5f,
            alpha = 0.9f
        )
        
        // Draw Ring
        drawCircle(
            color = Color(0xAAFFFFFF),
            center = center,
            radius = animatedRadius,
            style = Stroke(width = 4.dp.toPx())
        )
    }
}
