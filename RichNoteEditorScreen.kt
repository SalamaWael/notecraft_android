package com.notecraft.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.FormatListBulleted
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.notecraft.ui.components.MountainPreviewArtwork
import com.notecraft.ui.components.NoteCraftTopBar
import com.notecraft.ui.theme.*

@Composable
fun RichNoteEditorScreen(
    onBack: () -> Unit = {},
    onSave: (title: String, body: String) -> Unit = { _, _ -> },
    onOpenChecklist: () -> Unit = {}
) {
    var title by remember { mutableStateOf("") }
    var body by remember { mutableStateOf("") }
    var isBold by remember { mutableStateOf(false) }
    var isItalic by remember { mutableStateOf(false) }
    var isUnderline by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        NoteCraftTopBar(
            title = "New Note",
            onBackClick = onBack,
            trailingAction = {
                IconButton(onClick = { onSave(title, body) }) {
                    Icon(
                        imageVector = Icons.Rounded.Check,
                        contentDescription = "Save note",
                        tint = TealPrimary,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp)
        ) {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Note Title...", color = InkMuted) },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = FieldFill,
                    unfocusedContainerColor = FieldFill,
                    focusedBorderColor = TealPrimary,
                    unfocusedBorderColor = BorderSoft
                )
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Formatting toolbar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(FieldFill)
                    .border(1.dp, BorderSoft, RoundedCornerShape(12.dp))
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                FormatTextToggle("B", isBold, FontWeight.ExtraBold) { isBold = !isBold }
                FormatTextToggle("I", isItalic, FontWeight.Medium, italic = true) { isItalic = !isItalic }
                FormatTextToggle("U", isUnderline, FontWeight.Medium, underline = true) { isUnderline = !isUnderline }
                IconButton(onClick = {}, modifier = Modifier.size(34.dp)) {
                    Icon(Icons.AutoMirrored.Rounded.FormatListBulleted, "Bullet list", tint = InkDark, modifier = Modifier.size(19.dp))
                }
                IconButton(onClick = {}, modifier = Modifier.size(34.dp)) {
                    Icon(Icons.Rounded.FormatListNumbered, "Numbered list", tint = InkDark, modifier = Modifier.size(19.dp))
                }
                IconButton(onClick = {}, modifier = Modifier.size(34.dp)) {
                    Icon(Icons.Rounded.Link, "Insert link", tint = InkDark, modifier = Modifier.size(19.dp))
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 160.dp)
            ) {
                if (body.isEmpty()) {
                    Text(
                        text = "Write your note here...",
                        style = MaterialTheme.typography.bodyLarge.copy(color = InkMuted)
                    )
                }
                BasicTextField(
                    value = body,
                    onValueChange = { body = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 160.dp),
                    textStyle = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = if (isBold) FontWeight.Bold else FontWeight.Normal,
                        fontStyle = if (isItalic) FontStyle.Italic else FontStyle.Normal,
                        textDecoration = if (isUnderline) TextDecoration.Underline else TextDecoration.None,
                        color = InkDark
                    )
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Quick editor tools row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                EditorToolButton(Icons.Outlined.CheckBox, "Checklist", Modifier.weight(1f), onOpenChecklist)
                EditorToolButton(Icons.Outlined.Mic, "Audio", Modifier.weight(1f)) {}
                EditorToolButton(Icons.Outlined.Gesture, "Draw", Modifier.weight(1f)) {}
                EditorToolButton(Icons.Outlined.Description, "Template", Modifier.weight(1f)) {}
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Attached landscape image card
            MountainPreviewArtwork(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(172.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .border(1.dp, BorderSoft, RoundedCornerShape(18.dp))
            )

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun FormatTextToggle(
    label: String,
    active: Boolean,
    weight: FontWeight,
    italic: Boolean = false,
    underline: Boolean = false,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(34.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(if (active) TealChipBg else FieldFill)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            fontSize = 15.sp,
            fontWeight = weight,
            fontStyle = if (italic) FontStyle.Italic else FontStyle.Normal,
            textDecoration = if (underline) TextDecoration.Underline else TextDecoration.None,
            color = if (active) TealPrimary else InkDark
        )
    }
}

@Composable
private fun EditorToolButton(
    icon: ImageVector,
    label: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(FieldFill)
            .border(1.dp, BorderSoft, RoundedCornerShape(14.dp))
            .clickable { onClick() }
            .padding(vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = InkDark,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                color = InkDark,
                fontSize = 10.sp
            )
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun RichNoteEditorScreenPreview() {
    NoteCraftTheme {
        RichNoteEditorScreen()
    }
}
