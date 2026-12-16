package com.example.todoceria.ui

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.widget.Toast
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todoceria.data.Priority
import com.example.todoceria.data.TodoViewModel
import com.example.todoceria.ui.theme.Palette
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Composable
fun AddTaskScreen(
    vm: TodoViewModel,
    onBack: () -> Unit,
    onSavedSuccess: (String) -> Unit = { onBack() }
) {
    val context = LocalContext.current

    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var priority by remember { mutableStateOf(Priority.MEDIUM) }
    var dueMillis by remember {
        mutableStateOf(
            Calendar.getInstance().apply {
                add(Calendar.HOUR_OF_DAY, 1)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
            }.timeInMillis
        )
    }

    val cal = Calendar.getInstance().apply { timeInMillis = dueMillis }
    val dateText = SimpleDateFormat("MMMM dd, yyyy", Locale.US).format(Date(dueMillis))
    val timeText = SimpleDateFormat("hh:mm a", Locale.US).format(Date(dueMillis))

    val pickDate = {
        DatePickerDialog(
            context,
            { _, y, m, d ->
                dueMillis = Calendar.getInstance().apply {
                    timeInMillis = dueMillis
                    set(y, m, d)
                }.timeInMillis
            },
            cal.get(Calendar.YEAR),
            cal.get(Calendar.MONTH),
            cal.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    val pickTime = {
        TimePickerDialog(
            context,
            { _, hour, minute ->
                dueMillis = Calendar.getInstance().apply {
                    timeInMillis = dueMillis
                    set(Calendar.HOUR_OF_DAY, hour)
                    set(Calendar.MINUTE, minute)
                    set(Calendar.SECOND, 0)
                }.timeInMillis
            },
            cal.get(Calendar.HOUR_OF_DAY),
            cal.get(Calendar.MINUTE),
            false
        ).show()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Palette.Orange)
    ) {
        // Orange Header matching Image 3 Right ("X Back" pill + "Create New Task")
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(Color.White.copy(alpha = 0.25f))
                    .clickable(onClick = onBack)
                    .padding(horizontal = 14.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Filled.Close,
                    contentDescription = "Back",
                    tint = Color.White,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    "Back",
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Spacer(Modifier.height(14.dp))
            Text(
                "Create New Task",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        // Rounded Peach/Cream Sheet
        Surface(
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp),
            color = Palette.PeachSoft
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .navigationBarsPadding()
                    .padding(22.dp)
            ) {
                FieldLabel("Task Title")
                CleanCardInput(
                    value = title,
                    onValueChange = { title = it },
                    placeholder = "Finish landing page design",
                    singleLine = true
                )

                Spacer(Modifier.height(18.dp))
                FieldLabel("Description")
                CleanCardInput(
                    value = description,
                    onValueChange = { description = it },
                    placeholder = "Design the new landing page for the product launch.",
                    minLines = 3
                )

                Spacer(Modifier.height(18.dp))
                FieldLabel("Due Date & Time")
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    DateTimeCard(
                        text = dateText,
                        modifier = Modifier.weight(1.35f),
                        onClick = { pickDate() },
                        leadingIcon = {
                            Icon(
                                Icons.Filled.DateRange,
                                contentDescription = "Date",
                                tint = Palette.Ink.copy(alpha = 0.75f),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    )
                    DateTimeCard(
                        text = timeText,
                        modifier = Modifier.weight(1f),
                        onClick = { pickTime() },
                        leadingIcon = {
                            ClockIcon(
                                color = Palette.Ink.copy(alpha = 0.75f),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    )
                }

                Spacer(Modifier.height(18.dp))
                FieldLabel("Priority")
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Priority.values().forEach { p ->
                        PriorityChip(
                            label = priorityLabel(p),
                            color = priorityColor(p),
                            selected = priority == p,
                            modifier = Modifier.weight(1f),
                            onClick = { priority = p }
                        )
                    }
                }

                Spacer(Modifier.height(30.dp))
                Button(
                    onClick = {
                        if (title.isBlank()) {
                            Toast.makeText(context, "Judul tugas tidak boleh kosong", Toast.LENGTH_SHORT).show()
                        } else {
                            vm.addTask(title.trim(), description.trim(), dueMillis, priority) {
                                Toast.makeText(context, "Tugas berhasil disimpan!", Toast.LENGTH_SHORT).show()
                                onSavedSuccess("Tugas berhasil disimpan!")
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Palette.Orange)
                ) {
                    Text("Save", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun FieldLabel(text: String) {
    Text(
        text,
        fontSize = 15.sp,
        fontWeight = FontWeight.Bold,
        color = Palette.Ink,
        modifier = Modifier.padding(bottom = 8.dp)
    )
}

@Composable
private fun CleanCardInput(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    singleLine: Boolean = false,
    minLines: Int = 1
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = {
            Text(placeholder, color = Palette.Ink.copy(alpha = 0.4f), fontSize = 14.sp)
        },
        singleLine = singleLine,
        minLines = minLines,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .border(1.dp, Palette.Peach, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            focusedTextColor = Palette.Ink,
            unfocusedTextColor = Palette.Ink
        )
    )
}

@Composable
private fun DateTimeCard(
    text: String,
    modifier: Modifier,
    onClick: () -> Unit,
    leadingIcon: @Composable () -> Unit
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .border(1.dp, Palette.Peach, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        leadingIcon()
        Spacer(Modifier.width(8.dp))
        Text(
            text = text,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            color = Palette.Ink
        )
    }
}

@Composable
private fun ClockIcon(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val r = size.minDimension / 2f - 2f
        val center = Offset(size.width / 2f, size.height / 2f)
        drawCircle(color = color, radius = r, center = center, style = Stroke(width = 3.2f))
        drawLine(
            color = color,
            start = center,
            end = Offset(center.x, center.y - r * 0.55f),
            strokeWidth = 3.2f,
            cap = StrokeCap.Round
        )
        drawLine(
            color = color,
            start = center,
            end = Offset(center.x + r * 0.45f, center.y + r * 0.15f),
            strokeWidth = 3.2f,
            cap = StrokeCap.Round
        )
    }
}

@Composable
private fun PriorityChip(
    label: String,
    color: Color,
    selected: Boolean,
    modifier: Modifier,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(if (selected) color else color.copy(alpha = 0.12f))
            .border(
                width = 1.5.dp,
                color = if (selected) color else color.copy(alpha = 0.45f),
                shape = RoundedCornerShape(50)
            )
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            label,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = if (selected) Color.White else color
        )
    }
}
