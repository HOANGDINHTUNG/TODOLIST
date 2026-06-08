package com.example.todolist

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskDetailScreen(
    task: Task,
    onSaveClick: (Task) -> Unit,
    onBackClick: () -> Unit
) {
    // Local state for the task
    var title by remember { mutableStateOf(task.title ?: "") }
    var subtasks by remember { mutableStateOf(task.subtasks?.toList() ?: emptyList()) }
    var dueDate by remember { mutableStateOf(task.dueDate) }
    var reminderTime by remember { mutableStateOf(task.reminderTime) }
    
    // Dialog states
    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = dueDate ?: System.currentTimeMillis()
    )
    val timePickerState = rememberTimePickerState(
        initialHour = if (reminderTime != null) {
            val cal = Calendar.getInstance().apply { timeInMillis = reminderTime!! }
            cal.get(Calendar.HOUR_OF_DAY)
        } else 8,
        initialMinute = if (reminderTime != null) {
            val cal = Calendar.getInstance().apply { timeInMillis = reminderTime!! }
            cal.get(Calendar.MINUTE)
        } else 0
    )
    
    // Subtask calculation
    val completedSubtasks = subtasks.count { it.isCompleted }
    val totalSubtasks = subtasks.size
    val progress = if (totalSubtasks > 0) completedSubtasks.toFloat() / totalSubtasks else 0f
    
    com.example.todolist.ui.theme.TodoListTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Chi tiết công việc") },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background
                    )
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = {
                        val updatedTask = task
                        updatedTask.title = title
                        updatedTask.subtasks = subtasks.toMutableList()
                        updatedTask.dueDate = dueDate
                        updatedTask.reminderTime = reminderTime
                        if (totalSubtasks > 0) {
                            updatedTask.progress = (progress * 100).toInt()
                        }
                        onSaveClick(updatedTask)
                    },
                    containerColor = MaterialTheme.colorScheme.primary
                ) {
                    Icon(Icons.Default.Check, contentDescription = "Save Task", tint = MaterialTheme.colorScheme.onPrimary)
                }
            },
            containerColor = MaterialTheme.colorScheme.background
        ) { paddingValues ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 24.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // Large transparent header
                item {
                    TextField(
                        value = title,
                        onValueChange = { title = it },
                        textStyle = MaterialTheme.typography.headlineLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        ),
                        placeholder = { 
                            Text(
                                "Nhập tiêu đề...",
                                style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                            ) 
                        },
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            disabledContainerColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                            cursorColor = MaterialTheme.colorScheme.primary
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp)
                    )
                }
                
                // Date & Time Picker Row
                // Note: Material 3 DatePicker is available in compose 1.2+ but we will simulate picker dialogs
                // or use a clickable chip to trigger generic DatePicker behavior!
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Surface(
                            modifier = Modifier.weight(1f).clickable { showDatePicker = true },
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.DateRange, contentDescription = "Due Date", tint = MaterialTheme.colorScheme.primary)
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text("Đến hạn", style = MaterialTheme.typography.labelMedium)
                                    val dateStr = dueDate?.let { 
                                        SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date(it)) 
                                    } ?: "Hôm nay"
                                    Text(dateStr, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold))
                                }
                            }
                        }
                        
                        Surface(
                            modifier = Modifier.weight(1f).clickable { showTimePicker = true },
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.Notifications, contentDescription = "Reminder", tint = MaterialTheme.colorScheme.primary)
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text("Nhắc nhở", style = MaterialTheme.typography.labelMedium)
                                    val timeStr = reminderTime?.let { 
                                        SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(it)) 
                                    } ?: "Chưa đặt"
                                    Text(timeStr, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold))
                                }
                            }
                        }
                    }
                }
                
                // Subtasks Section (VIP part)
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Danh sách công việc nhỏ ($completedSubtasks/$totalSubtasks)",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Progress Bar
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant,
                        strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                }
                
                // Subtask Items
                items(subtasks, key = { it.id }) { subtask ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                subtasks = subtasks.map { s -> 
                                    if (s.id == subtask.id) {
                                        val newSubtask = Subtask(s.id, s.title, !s.isCompleted)
                                        newSubtask
                                    } else s 
                                }
                            }
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = subtask.isCompleted,
                            onCheckedChange = null,
                            colors = CheckboxDefaults.colors(checkedColor = MaterialTheme.colorScheme.primary)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        androidx.compose.foundation.text.BasicTextField(
                            value = subtask.title,
                            onValueChange = { newTitle ->
                                subtasks = subtasks.map { s -> 
                                    if (s.id == subtask.id) Subtask(s.id, newTitle, s.isCompleted) else s 
                                }
                            },
                            textStyle = MaterialTheme.typography.bodyLarge.copy(
                                textDecoration = if (subtask.isCompleted) androidx.compose.ui.text.style.TextDecoration.LineThrough else null,
                                color = if (subtask.isCompleted) MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f) else MaterialTheme.colorScheme.onBackground
                            ),
                            cursorBrush = androidx.compose.ui.graphics.SolidColor(if (MaterialTheme.colorScheme.background == Color.Black) Color.White else Color.Black),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                
                // Add Subtask button
                item {
                    TextButton(
                        onClick = {
                            val newSubtask = Subtask(UUID.randomUUID().toString(), "Công việc nhỏ mới...", false)
                            subtasks = subtasks + newSubtask
                        },
                        modifier = Modifier.padding(top = 8.dp)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Add")
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Thêm bước nhỏ", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold))
                    }
                    Spacer(modifier = Modifier.height(80.dp))
                }
            }
            
            // Native Date Picker
            if (showDatePicker) {
                DatePickerDialog(
                    onDismissRequest = { showDatePicker = false },
                    confirmButton = {
                        TextButton(onClick = {
                            dueDate = datePickerState.selectedDateMillis
                            showDatePicker = false
                        }) { Text("Lưu") }
                    },
                    dismissButton = {
                        TextButton(onClick = { showDatePicker = false }) { Text("Hủy") }
                    }
                ) {
                    DatePicker(state = datePickerState)
                }
            }
            
            // Native Time Picker
            if (showTimePicker) {
                AlertDialog(
                    onDismissRequest = { showTimePicker = false },
                    confirmButton = {
                        TextButton(onClick = {
                            val cal = Calendar.getInstance()
                            cal.set(Calendar.HOUR_OF_DAY, timePickerState.hour)
                            cal.set(Calendar.MINUTE, timePickerState.minute)
                            reminderTime = cal.timeInMillis
                            showTimePicker = false
                        }) { Text("Lưu") }
                    },
                    dismissButton = {
                        TextButton(onClick = { showTimePicker = false }) { Text("Hủy") }
                    },
                    text = {
                        TimePicker(state = timePickerState)
                    }
                )
            }
        }
    }
}

object TaskDetailScreenWrapper {
    @JvmStatic
    fun setTaskDetailContent(
        composeView: ComposeView,
        task: Task,
        onSaveClick: java.util.function.Consumer<Task>,
        onBackClick: Runnable
    ) {
        composeView.setContent {
            TaskDetailScreen(
                task = task,
                onSaveClick = { t -> onSaveClick.accept(t) },
                onBackClick = { onBackClick.run() }
            )
        }
    }
}
