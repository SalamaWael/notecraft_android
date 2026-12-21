package com.notecraft.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.notecraft.ui.components.NoteCraftPrimaryButton
import com.notecraft.ui.components.OrganicWaveBackground
import com.notecraft.ui.theme.*

private data class OnboardingPage(
    val title: String,
    val description: String
)

private val onboardingPages = listOf(
    OnboardingPage(
        title = "Organize Smarter",
        description = "Keep your notes well organized with folders and tags."
    ),
    OnboardingPage(
        title = "Capture Every Idea",
        description = "Write rich notes, record audio memos, and attach sketches easily."
    ),
    OnboardingPage(
        title = "Stay on Schedule",
        description = "Connect your tasks and reminders directly to your calendar."
    )
)

@Composable
fun OnboardingScreen(
    onSkip: () -> Unit = {},
    onNext: () -> Unit = {}
) {
    var currentPage by remember { mutableIntStateOf(0) }
    val page = onboardingPages[currentPage]

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite)
    ) {
        OrganicWaveBackground(
            showTopWave = false,
            showBottomWave = true,
            darkBottomWave = false
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(onClick = onSkip) {
                    Text(
                        text = "Skip",
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = InkDark,
                            fontWeight = FontWeight.Medium
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.weight(0.5f))

            OnboardingChecklistIllustration(
                modifier = Modifier.size(230.dp)
            )

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = page.title,
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontSize = 27.sp,
                    color = InkDark
                ),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = page.description,
                style = MaterialTheme.typography.bodyLarge.copy(
                    color = InkMuted,
                    lineHeight = 23.sp
                ),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(34.dp))

            // Page indicator dots
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                onboardingPages.indices.forEach { index ->
                    val isActive = index == currentPage
                    Box(
                        modifier = Modifier
                            .size(if (isActive) 9.dp else 8.dp)
                            .clip(CircleShape)
                            .background(if (isActive) TealPrimary else Color(0xFFCBD9DC))
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            NoteCraftPrimaryButton(
                text = if (currentPage == onboardingPages.lastIndex) "Get Started" else "Next",
                trailingIcon = Icons.AutoMirrored.Rounded.ArrowForward,
                onClick = {
                    if (currentPage < onboardingPages.lastIndex) {
                        currentPage += 1
                    } else {
                        onNext()
                    }
                }
            )

            Spacer(modifier = Modifier.weight(0.8f))
        }
    }
}

@Composable
private fun OnboardingChecklistIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Soft mint halo
        drawCircle(
            color = Color(0xFFEAF4F4),
            radius = w * 0.42f,
            center = Offset(w * 0.5f, h * 0.52f)
        )

        // Botanical leaf on right
        val leafPath = Path().apply {
            moveTo(w * 0.64f, h * 0.72f)
            quadraticTo(w * 0.90f, h * 0.46f, w * 0.80f, h * 0.22f)
            quadraticTo(w * 0.56f, h * 0.42f, w * 0.64f, h * 0.72f)
            close()
        }
        drawPath(
            path = leafPath,
            brush = Brush.linearGradient(listOf(TealSoft, LeafGreen))
        )

        // Tilted checklist board
        rotate(degrees = -9f, pivot = Offset(w * 0.48f, h * 0.50f)) {
            drawRoundRect(
                color = SurfaceWhite,
                topLeft = Offset(w * 0.22f, h * 0.16f),
                size = Size(w * 0.50f, h * 0.66f),
                cornerRadius = CornerRadius(w * 0.08f, w * 0.08f)
            )
            drawRoundRect(
                color = TealPrimary,
                topLeft = Offset(w * 0.22f, h * 0.16f),
                size = Size(w * 0.50f, h * 0.66f),
                cornerRadius = CornerRadius(w * 0.08f, w * 0.08f),
                style = Stroke(width = w * 0.028f)
            )
            // Top clip rings
            listOf(0.32f, 0.45f, 0.58f).forEach { rx ->
                drawRoundRect(
                    color = TealSoft,
                    topLeft = Offset(w * rx, h * 0.12f),
                    size = Size(w * 0.055f, h * 0.09f),
                    cornerRadius = CornerRadius(8f, 8f)
                )
            }
            // Three check rows
            listOf(0.34f, 0.50f, 0.66f).forEach { ry ->
                val checkPath = Path().apply {
                    moveTo(w * 0.29f, h * ry)
                    lineTo(w * 0.33f, h * (ry + 0.04f))
                    lineTo(w * 0.40f, h * (ry - 0.04f))
                }
                drawPath(
                    path = checkPath,
                    color = LeafGreen,
                    style = Stroke(width = w * 0.028f, cap = StrokeCap.Round)
                )
                drawLine(
                    color = Color(0xFFB7CFD3),
                    start = Offset(w * 0.45f, h * ry),
                    end = Offset(w * 0.63f, h * ry),
                    strokeWidth = w * 0.028f,
                    cap = StrokeCap.Round
                )
            }
        }
        // Small warm sparkle accent
        drawCircle(color = AmberAccent, radius = w * 0.026f, center = Offset(w * 0.17f, h * 0.22f))
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun OnboardingScreenPreview() {
    NoteCraftTheme {
        OnboardingScreen()
    }
}
