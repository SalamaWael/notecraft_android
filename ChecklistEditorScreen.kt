package com.notecraft.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.notecraft.model.ChecklistItem
import com.notecraft.model.SampleNotes
import com.notecraft.ui.components.NoteCraftTopBar
import com.notecraft.ui.components.OrganicWaveBackground
import com.notecraft.ui.theme.*

@Composable
fun ChecklistEditorScreen(
    title: String = "Shopping List",
    onBack: () -> Unit = {},
    onSave: (List<ChecklistItem>) -> Unit = {}
) {
    var items by remember { mutableStateOf(SampleNotes.defaultChecklist) }
    val completedCount = items.count { it.isChecked }
    val targetProgress = if (items.isEmpty()) 0f else completedCount.toFloat() / items.size
    val animatedProgress by animateFloatAsState(
        targetValue = targetProgress,
        label = "checklistProgress"
    )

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
        ) {
            NoteCraftTopBar(
                title = title,
                onBackClick = onBack,
                trailingAction = {
                    IconButton(onClick = { onSave(items) }) {
                        Icon(
                            imageVector = Icons.Rounded.Check,
                            contentDescription = "Save checklist",
                            tint = TealPrimary,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                }
            )

            // Progress bar + counter
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                LinearProgressIndicator(
                    progress = { animatedProgress },
                    modifier = Modifier
                        .weight(1f)
                        .height(9.dp)
                        .clip(RoundedCornerShape(50)),
                    color = TealPrimary,
                    trackColor = Color(0xFFDFEBED)
                )
                Spacer(modifier = Modifier.width(14.dp))
                Text(
                    text = "$completedCount / ${items.size}",
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = InkDark,
                        fontWeight = FontWeight.Bold
                    )
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 6.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(items, key = { it.id }) { item ->
                    ChecklistRow(
                        item = item,
                        onToggle = {
                            items = items.map {
                                if (it.id == item.id) it.copy(isChecked = !it.isChecked) else it
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun ChecklistRow(
    item: ChecklistItem,
    onToggle: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable { onToggle() }
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(26.dp)
                .clip(RoundedCornerShape(7.dp))
                .background(if (item.isChecked) TealPrimary else SurfaceWhite)
                .border(
                    width = 1.6.dp,
                    color = if (item.isChecked) TealPrimary else BorderSoft,
                    shape = RoundedCornerShape(7.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            if (item.isChecked) {
                Icon(
                    imageVector = Icons.Rounded.Check,
                    contentDescription = "Checked",
                    tint = SurfaceWhite,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
        Spacer(modifier = Modifier.width(14.dp))
        Text(
            text = item.text,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = FontWeight.Medium,
                color = if (item.isChecked) InkMuted else InkDark,
                textDecoration = if (item.isChecked) TextDecoration.LineThrough else TextDecoration.None
            )
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ChecklistEditorScreenPreview() {
    NoteCraftTheme {
        ChecklistEditorScreen()
    }
}
