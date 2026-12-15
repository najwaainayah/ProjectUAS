package com.example.todoceria.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.todoceria.data.Priority
import com.example.todoceria.data.TaskEntity
import com.example.todoceria.data.TodoViewModel
import com.example.todoceria.ui.theme.Palette
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val dayColors = listOf(
    Palette.Orange,
    Palette.Blue,
    Palette.Green,
    Palette.Red,
    Palette.Orange,
    Palette.Blue,
    Palette.Green
)

@Composable
fun HomeScreen(
    vm: TodoViewModel,
    onProfileClick: () -> Unit = {}
) {
    val tasks by vm.tasks.collectAsStateCompat()
    val profile by vm.profile.collectAsStateCompat()
    var selectedIndex by remember { mutableStateOf<Int?>(null) }

    val avatarIndex = profile?.avatarIndex ?: 0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Palette.White)
            .statusBarsPadding()
    ) {
        // Header (no burger menu, matching user requirement)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    "Todo Ceria",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Palette.Orange
                )
                Text(
                    "Daily Task",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = Palette.Ink
                )
                Text(
                    "Halo, ${profile?.name ?: "Teman"}",
                    fontSize = 13.sp,
                    color = Palette.Ink.copy(alpha = 0.6f)
                )
            }
            DoodleAvatar(
                index = avatarIndex,
                size = 52.dp,
                borderColor = Palette.Orange,
                borderWidth = 2.dp,
                modifier = Modifier.clickable(onClick = onProfileClick)
            )
        }

        // Rounded Peach Timeline Sheet
        Surface(
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp),
            color = Palette.Peach.copy(alpha = 0.42f)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 24.dp, bottom = 36.dp)
            ) {
                itemsIndexed(dayNames) { index, name ->
                    val dayTasks = tasks.filter { it.dayOfWeek == index + 1 }
                    TimelineDayRow(
                        dayName = name,
                        color = dayColors[index % dayColors.size],
                        tasks = dayTasks,
                        isLast = index == dayNames.lastIndex,
                        onClick = { selectedIndex = index }
                    )
                }
            }
        }
    }

    selectedIndex?.let { index ->
        DayTasksDialog(
            dayName = dayNames[index],
            color = dayColors[index % dayColors.size],
            tasks = tasks.filter { it.dayOfWeek == index + 1 },
            onToggle = vm::toggleTask,
            onDelete = vm::deleteTask,
            onDismiss = { selectedIndex = null }
        )
    }
}

@Composable
private fun TimelineDayRow(
    dayName: String,
    color: Color,
    tasks: List<TaskEntity>,
    isLast: Boolean,
    onClick: () -> Unit
) {
    val doneCount = tasks.count { it.isDone }
    val timeFormatter = remember { SimpleDateFormat("hh:mm a", Locale.US) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
    ) {
        // Left timeline column: vertical day pill + dashed connector
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.width(48.dp)
        ) {
            Box(
                modifier = Modifier
                    .width(42.dp)
                    .height(92.dp)
                    .clip(RoundedCornerShape(22.dp))
                    .background(color)
                    .clickable(onClick = onClick),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = dayName,
                    color = Color.White,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier.rotate(-90f)
                )
            }
            if (!isLast) {
                Canvas(
                    modifier = Modifier
                        .width(2.dp)
                        .weight(1f)
                        .padding(vertical = 4.dp)
                ) {
                    drawLine(
                        color = color.copy(alpha = 0.5f),
                        start = Offset(size.width / 2, 0f),
                        end = Offset(size.width / 2, size.height),
                        strokeWidth = 4f,
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
                    )
                }
            }
        }

        Spacer(Modifier.width(14.dp))

        // Right card: task summary for that day
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(bottom = if (isLast) 0.dp else 18.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(color.copy(alpha = 0.22f))
                .border(1.dp, color.copy(alpha = 0.25f), RoundedCornerShape(20.dp))
                .clickable(onClick = onClick)
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                val timeHeader = if (tasks.isEmpty()) {
                    "Belum ada tugas"
                } else {
                    val firstTime = timeFormatter.format(Date(tasks.first().dueMillis))
                    if (tasks.size == 1) firstTime else "$firstTime • ${tasks.size} tugas"
                }
                Text(
                    text = timeHeader,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = color,
                    modifier = Modifier.weight(1f)
                )
                if (tasks.isNotEmpty()) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(Color.White.copy(alpha = 0.75f))
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(
                            "$doneCount/${tasks.size}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = color
                        )
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            if (tasks.isEmpty()) {
                Text(
                    text = "Ketuk untuk melihat detail tugas",
                    fontSize = 13.sp,
                    color = Palette.Ink.copy(alpha = 0.55f)
                )
            } else {
                tasks.take(3).forEach { task ->
                    val pColor = priorityColor(Priority.valueOf(task.priority))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(vertical = 2.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(7.dp)
                                .clip(CircleShape)
                                .background(pColor)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = task.title,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            color = Palette.Ink.copy(alpha = if (task.isDone) 0.45f else 0.9f),
                            textDecoration = if (task.isDone) TextDecoration.LineThrough else null,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        if (task.isDone) {
                            Icon(
                                Icons.Filled.Check,
                                contentDescription = "Selesai",
                                tint = Palette.Green,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }
                }
                if (tasks.size > 3) {
                    Text(
                        text = "+${tasks.size - 3} tugas lainnya...",
                        fontSize = 11.sp,
                        color = Palette.Ink.copy(alpha = 0.6f),
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun DayTasksDialog(
    dayName: String,
    color: Color,
    tasks: List<TaskEntity>,
    onToggle: (TaskEntity) -> Unit,
    onDelete: (TaskEntity) -> Unit,
    onDismiss: () -> Unit
) {
    val doneCount = tasks.count { it.isDone }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(28.dp),
            color = Palette.White,
            shadowElevation = 12.dp
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            dayName,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = color
                        )
                        Text(
                            if (tasks.isEmpty()) "Belum ada tugas"
                            else "${tasks.size} tugas • $doneCount selesai",
                            fontSize = 13.sp,
                            color = Palette.Ink.copy(alpha = 0.6f)
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Filled.Close, contentDescription = "Tutup", tint = Palette.Ink)
                    }
                }
                Spacer(Modifier.height(14.dp))

                if (tasks.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .background(Palette.PeachSoft)
                            .padding(vertical = 28.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "Belum ada tugas untuk hari $dayName",
                            color = Palette.Ink.copy(alpha = 0.6f),
                            fontSize = 14.sp
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.heightIn(max = 420.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(tasks, key = { it.id }) { task ->
                            TaskDetailCard(
                                task = task,
                                onToggle = { onToggle(task) },
                                onDelete = { onDelete(task) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TaskDetailCard(
    task: TaskEntity,
    onToggle: () -> Unit,
    onDelete: () -> Unit
) {
    val priority = Priority.valueOf(task.priority)
    val pColor = priorityColor(priority)
    val dateFormat = remember { SimpleDateFormat("MMMM dd, yyyy", Locale.US) }
    val timeFormat = remember { SimpleDateFormat("hh:mm a", Locale.US) }
    val dateStr = dateFormat.format(Date(task.dueMillis))
    val timeStr = timeFormat.format(Date(task.dueMillis))

    // Card background adapts to task priority
    val cardBg = pColor.copy(alpha = if (task.isDone) 0.08f else 0.16f)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .clip(RoundedCornerShape(16.dp))
            .background(cardBg)
            .border(1.dp, pColor.copy(alpha = 0.35f), RoundedCornerShape(16.dp))
            .clickable(onClick = onToggle),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .width(7.dp)
                .fillMaxHeight()
                .background(pColor)
        )
        Checkbox(
            checked = task.isDone,
            onCheckedChange = { onToggle() },
            colors = CheckboxDefaults.colors(
                checkedColor = pColor,
                uncheckedColor = pColor,
                checkmarkColor = Color.White
            )
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(vertical = 12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = task.title,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Palette.Ink.copy(alpha = if (task.isDone) 0.45f else 1f),
                    textDecoration = if (task.isDone) TextDecoration.LineThrough else null,
                    modifier = Modifier.weight(1f)
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(pColor)
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(
                        priorityLabel(priority),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
            if (task.description.isNotBlank()) {
                Spacer(Modifier.height(3.dp))
                Text(
                    text = task.description,
                    fontSize = 13.sp,
                    color = Palette.Ink.copy(alpha = if (task.isDone) 0.4f else 0.72f),
                    textDecoration = if (task.isDone) TextDecoration.LineThrough else null
                )
            }
            Spacer(Modifier.height(6.dp))
            Text(
                text = "$dateStr • $timeStr",
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = pColor
            )
        }
        IconButton(onClick = onDelete, modifier = Modifier.size(36.dp)) {
            Icon(
                Icons.Filled.Delete,
                contentDescription = "Hapus tugas",
                tint = Palette.Ink.copy(alpha = 0.4f),
                modifier = Modifier.size(18.dp)
            )
        }
    }
}
