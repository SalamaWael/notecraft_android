package com.notecraft.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.notecraft.ui.components.NoteCraftPrimaryButton
import com.notecraft.ui.components.NoteCraftTopBar
import com.notecraft.ui.theme.*

private val dateFilterOptions = listOf("Any Date", "Today", "Last 7 Days", "Last 30 Days")

@Composable
fun SmartSearchScreen(
    onBack: () -> Unit = {},
    onApplyFilters: (query: String, colorIndex: Int?, types: Set<String>, date: String) -> Unit = { _, _, _, _ -> }
) {
    var query by remember { mutableStateOf("") }
    var selectedColorIndex by remember { mutableStateOf<Int?>(0) }
    var withChecklist by remember { mutableStateOf(false) }
    var withReminder by remember { mutableStateOf(false) }
    var withAttachments by remember { mutableStateOf(false) }
    var selectedDate by remember { mutableStateOf(dateFilterOptions.first()) }
    var dateExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        NoteCraftTopBar(title = "Search Notes", onBackClick = onBack)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 10.dp)
        ) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Search in your notes...", color = InkMuted) },
                leadingIcon = { Icon(Icons.Rounded.Search, null, tint = InkMuted) },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = FieldFill,
                    unfocusedContainerColor = FieldFill,
                    focusedBorderColor = TealPrimary,
                    unfocusedBorderColor = BorderSoft
                )
            )

            Spacer(modifier = Modifier.height(26.dp))

            Text(
                text = "Filter by Color",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            )
            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                NoteFilterColors.forEachIndexed { index, swatchColor ->
                    val selected = selectedColorIndex == index
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(swatchColor)
                            .border(
                                width = if (selected) 2.5.dp else 0.dp,
                                color = if (selected) InkDark else swatchColor,
                                shape = CircleShape
                            )
                            .clickable {
                                selectedColorIndex = if (selected) null else index
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        if (selected) {
                            Icon(
                                imageVector = Icons.Rounded.Check,
                                contentDescription = "Selected color",
                                tint = SurfaceWhite,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "Filter by Type",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            )
            Spacer(modifier = Modifier.height(8.dp))

            FilterCheckboxRow("With Checklist", withChecklist) { withChecklist = it }
            FilterCheckboxRow("With Reminder", withReminder) { withReminder = it }
            FilterCheckboxRow("With Attachments", withAttachments) { withAttachments = it }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Filter by Date",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            )
            Spacer(modifier = Modifier.height(12.dp))

            Box(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(FieldFill)
                        .border(1.dp, BorderSoft, RoundedCornerShape(14.dp))
                        .clickable { dateExpanded = true }
                        .padding(horizontal = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.CalendarToday,
                        contentDescription = null,
                        tint = InkDark,
                        modifier = Modifier.size(19.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = selectedDate,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        imageVector = Icons.Rounded.KeyboardArrowDown,
                        contentDescription = null,
                        tint = InkMuted
                    )
                }

                DropdownMenu(
                    expanded = dateExpanded,
                    onDismissRequest = { dateExpanded = false }
                ) {
                    dateFilterOptions.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                selectedDate = option
                                dateExpanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            NoteCraftPrimaryButton(
                text = "Apply Filters",
                onClick = {
                    val selectedTypes = buildSet {
                        if (withChecklist) add("checklist")
                        if (withReminder) add("reminder")
                        if (withAttachments) add("attachments")
                    }
                    onApplyFilters(query, selectedColorIndex, selectedTypes, selectedDate)
                }
            )
        }
    }
}

@Composable
private fun FilterCheckboxRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .clickable { onCheckedChange(!checked) }
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = TealPrimary,
                uncheckedColor = BorderSoft
            )
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun SmartSearchScreenPreview() {
    NoteCraftTheme {
        SmartSearchScreen()
    }
}
