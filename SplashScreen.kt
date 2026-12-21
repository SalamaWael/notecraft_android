package com.notecraft.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.notecraft.ui.components.NoteCraftLogoMark
import com.notecraft.ui.components.OrganicWaveBackground
import com.notecraft.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onFinished: () -> Unit = {}
) {
    var progressTarget by remember { mutableFloatStateOf(0.15f) }
    val progress by animateFloatAsState(
        targetValue = progressTarget,
        animationSpec = tween(durationMillis = 1400),
        label = "splashProgress"
    )

    LaunchedEffect(Unit) {
        progressTarget = 0.65f
        delay(1600)
        progressTarget = 1f
        delay(450)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CanvasSoft)
    ) {
        OrganicWaveBackground(
            showTopWave = true,
            showBottomWave = true,
            darkBottomWave = true
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp)
                .padding(bottom = 72.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            NoteCraftLogoMark(size = 112.dp)

            Spacer(modifier = Modifier.height(26.dp))

            Text(
                text = "NoteCraft",
                style = MaterialTheme.typography.displayLarge.copy(
                    fontSize = 38.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = TealDark
                )
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Smart Notes. Greater Ideas.",
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Medium,
                    fontStyle = FontStyle.Italic,
                    color = InkDark.copy(alpha = 0.85f)
                )
            )

            Spacer(modifier = Modifier.height(34.dp))

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .width(164.dp)
                    .height(6.dp)
                    .clip(RoundedCornerShape(50)),
                color = TealPrimary,
                trackColor = Color(0xFFD5E6E8)
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun SplashScreenPreview() {
    NoteCraftTheme {
        SplashScreen()
    }
}
