package com.notecraft.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.notecraft.model.BottomNavTab
import com.notecraft.ui.theme.*

@Composable
fun NoteCraftLogoMark(
    modifier: Modifier = Modifier,
    size: Dp = 104.dp
) {
    Box(
        modifier = modifier
            .size(size)
            .shadow(16.dp, RoundedCornerShape(size * 0.28f), ambientColor = TealDark.copy(alpha = 0.25f))
            .clip(RoundedCornerShape(size * 0.28f))
            .background(
                Brush.linearGradient(
                    colors = listOf(TealDark, TealPrimary, Color(0xFF1F7480))
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(size * 0.14f)) {
            val w = this.size.width
            val h = this.size.height

            // Tilted cream notepad
            rotate(degrees = -10f, pivot = Offset(w * 0.44f, h * 0.52f)) {
                drawRoundRect(
                    color = Color(0xFFFAF6EE),
                    topLeft = Offset(w * 0.16f, h * 0.18f),
                    size = Size(w * 0.52f, h * 0.66f),
                    cornerRadius = CornerRadius(w * 0.08f, w * 0.08f)
                )
                // Spiral rings
                val ringPositions = listOf(0.28f, 0.42f, 0.56f)
                ringPositions.forEach { rx ->
                    drawRoundRect(
                        color = TealSoft,
                        topLeft = Offset(w * rx, h * 0.12f),
                        size = Size(w * 0.06f, h * 0.12f),
                        cornerRadius = CornerRadius(4f, 4f)
                    )
                }
                // Note lines
                listOf(0.38f, 0.50f, 0.62f).forEachIndexed { idx, ry ->
                    drawLine(
                        color = TealDark,
                        start = Offset(w * 0.25f, h * ry),
                        end = Offset(w * if (idx == 2) 0.46f else 0.56f, h * ry),
                        strokeWidth = w * 0.045f,
                        cap = StrokeCap.Round
                    )
                }
            }

            // Feather quill
            val featherPath = Path().apply {
                moveTo(w * 0.46f, h * 0.78f)
                quadraticTo(w * 0.56f, h * 0.34f, w * 0.88f, h * 0.20f)
                quadraticTo(w * 0.86f, h * 0.58f, w * 0.50f, h * 0.76f)
                close()
            }
            drawPath(
                path = featherPath,
                brush = Brush.linearGradient(listOf(LeafGreen, Color(0xFF5FC4B0)))
            )
            drawLine(
                color = SurfaceWhite.copy(alpha = 0.7f),
                start = Offset(w * 0.46f, h * 0.78f),
                end = Offset(w * 0.80f, h * 0.28f),
                strokeWidth = w * 0.024f,
                cap = StrokeCap.Round
            )

            // Tiny gold sparkles
            drawCircle(color = AmberAccent, radius = w * 0.032f, center = Offset(w * 0.82f, h * 0.82f))
            drawCircle(color = AmberAccent.copy(alpha = 0.85f), radius = w * 0.022f, center = Offset(w * 0.20f, h * 0.14f))
        }
    }
}

@Composable
fun OrganicWaveBackground(
    modifier: Modifier = Modifier,
    showTopWave: Boolean = true,
    showBottomWave: Boolean = true,
    darkBottomWave: Boolean = true
) {
    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        if (showTopWave) {
            val topPath = Path().apply {
                moveTo(w * 0.35f, 0f)
                quadraticTo(w * 0.48f, h * 0.13f, w, h * 0.16f)
                lineTo(w, 0f)
                close()
            }
            drawPath(topPath, color = Color(0xFFDCEEEB))
        }

        if (showBottomWave) {
            val sandPath = Path().apply {
                moveTo(0f, h * 0.76f)
                cubicTo(w * 0.28f, h * 0.70f, w * 0.56f, h * 0.85f, w, h * 0.78f)
                lineTo(w, h)
                lineTo(0f, h)
                close()
            }
            drawPath(sandPath, color = WaveSand)

            if (darkBottomWave) {
                val tealBack = Path().apply {
                    moveTo(0f, h * 0.86f)
                    cubicTo(w * 0.32f, h * 0.80f, w * 0.62f, h * 0.92f, w, h * 0.82f)
                    lineTo(w, h)
                    lineTo(0f, h)
                    close()
                }
                drawPath(tealBack, color = TealSoft.copy(alpha = 0.55f))

                val tealFront = Path().apply {
                    moveTo(0f, h * 0.92f)
                    cubicTo(w * 0.36f, h * 0.84f, w * 0.68f, h * 0.96f, w, h * 0.86f)
                    lineTo(w, h)
                    lineTo(0f, h)
                    close()
                }
                drawPath(tealFront, color = TealPrimary)
            }
        }
    }
}

@Composable
fun NoteCraftPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    trailingIcon: ImageVector? = null
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = TealPrimary,
            contentColor = SurfaceWhite
        ),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium.copy(
                color = SurfaceWhite,
                fontWeight = FontWeight.SemiBold
            )
        )
        if (trailingIcon != null) {
            Spacer(Modifier.width(8.dp))
            Icon(
                imageVector = trailingIcon,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
fun NoteCraftTopBar(
    title: String,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    trailingAction: @Composable (() -> Unit)? = null
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        IconButton(onClick = onBackClick) {
            Icon(
                imageVector = Icons.Rounded.ChevronLeft,
                contentDescription = "Back",
                tint = InkDark,
                modifier = Modifier.size(28.dp)
            )
        }
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge.copy(fontSize = 17.sp),
            color = InkDark
        )
        Box(modifier = Modifier.size(48.dp), contentAlignment = Alignment.Center) {
            trailingAction?.invoke()
        }
    }
}

@Composable
fun NoteCraftBottomBar(
    selectedTab: BottomNavTab,
    onTabSelected: (BottomNavTab) -> Unit,
    modifier: Modifier = Modifier,
    showCenterAddButton: Boolean = false,
    onCenterAddClick: () -> Unit = {}
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = SurfaceWhite,
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(68.dp)
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            BottomNavItem(
                label = "Home",
                icon = if (selectedTab == BottomNavTab.HOME) Icons.Rounded.Home else Icons.Outlined.Home,
                selected = selectedTab == BottomNavTab.HOME,
                onClick = { onTabSelected(BottomNavTab.HOME) }
            )
            BottomNavItem(
                label = "Folders",
                icon = if (selectedTab == BottomNavTab.FOLDERS) Icons.Rounded.Folder else Icons.Outlined.Folder,
                selected = selectedTab == BottomNavTab.FOLDERS,
                onClick = { onTabSelected(BottomNavTab.FOLDERS) }
            )
            if (showCenterAddButton) {
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(CircleShape)
                        .background(TealPrimary)
                        .clickable { onCenterAddClick() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Add,
                        contentDescription = "New Note",
                        tint = SurfaceWhite,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }
            BottomNavItem(
                label = "Calendar",
                icon = if (selectedTab == BottomNavTab.CALENDAR) Icons.Rounded.CalendarMonth else Icons.Outlined.CalendarMonth,
                selected = selectedTab == BottomNavTab.CALENDAR,
                onClick = { onTabSelected(BottomNavTab.CALENDAR) }
            )
            BottomNavItem(
                label = "Profile",
                icon = if (selectedTab == BottomNavTab.PROFILE) Icons.Rounded.Person else Icons.Outlined.Person,
                selected = selectedTab == BottomNavTab.PROFILE,
                onClick = { onTabSelected(BottomNavTab.PROFILE) }
            )
        }
    }
}

@Composable
private fun BottomNavItem(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit
) {
    val tint = if (selected) TealPrimary else InkMuted
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .padding(horizontal = 10.dp, vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = tint,
            modifier = Modifier.size(22.dp)
        )
        Spacer(Modifier.height(2.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                color = tint,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
            )
        )
    }
}

@Composable
fun MountainPreviewArtwork(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        drawRect(color = Color(0xFFF1F7F7))
        // Sun
        drawCircle(color = AmberAccent, radius = w * 0.08f, center = Offset(w * 0.56f, h * 0.30f))
        // Back mountain range
        val backPath = Path().apply {
            moveTo(0f, h * 0.72f)
            lineTo(w * 0.25f, h * 0.36f)
            lineTo(w * 0.50f, h * 0.66f)
            lineTo(w * 0.78f, h * 0.34f)
            lineTo(w, h * 0.64f)
            lineTo(w, h)
            lineTo(0f, h)
            close()
        }
        drawPath(backPath, color = Color(0xFF7CB2BC))
        // Front mountain range
        val frontPath = Path().apply {
            moveTo(0f, h * 0.85f)
            lineTo(w * 0.32f, h * 0.52f)
            lineTo(w * 0.64f, h * 0.78f)
            lineTo(w * 0.90f, h * 0.48f)
            lineTo(w, h * 0.62f)
            lineTo(w, h)
            lineTo(0f, h)
            close()
        }
        drawPath(frontPath, color = TealPrimary)
    }
}
