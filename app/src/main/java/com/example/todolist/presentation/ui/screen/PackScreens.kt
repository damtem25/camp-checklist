package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.todolist.R
import com.example.todolist.domain.model.TodoItem
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.todolist.presentation.ui.component.*

@Composable
fun TodoListScreen(width: WindowWidthSizeClass, tasks: List<TodoItem>,
                   count: Int, add: () -> Unit, clear: () -> Unit,
                   check: (Int) -> Unit, open: (Int) -> Unit, guide: () -> Unit) {
    val split = when (width) {
        WindowWidthSizeClass.Compact -> false
        WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> true
        else -> false
    }
    var selected by rememberSaveable { mutableIntStateOf(tasks.first().id) }
    Row(Modifier.fillMaxSize(), horizontalArrangement = Arrangement.spacedBy(18.dp)) {
        LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item { TripHeader(tasks) }
            item { Text("Перед выходом", style = MaterialTheme.typography.titleLarge) }
            item {
                Surface(shape = MaterialTheme.shapes.medium) {
                    Column {
                        tasks.forEachIndexed { index, task ->
                            if (index > 0) HorizontalDivider()
                            Row(Modifier.fillMaxWidth().testTag("task-${task.id}")
                                .clickable { if (split) selected = task.id else open(task.id) }
                                .padding(horizontal = 6.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically) {
                                Checkbox(task.isCompleted, { check(task.id) },
                                    Modifier.testTag("tick-${task.id}"))
                                Text(task.title, Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge)
                                Text("›", Modifier.padding(end = 10.dp), style = MaterialTheme.typography.titleLarge)
                            }
                        }
                    }
                }
            }
            item { WaterPanel(count, add, clear) }
            item {
                Button(onClick = guide, modifier = Modifier.fillMaxWidth().height(54.dp),
                    shape = MaterialTheme.shapes.medium,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer)) {
                    Text("Справочник снаряжения")
                }
            }
        }
        if (split) {
            Box(Modifier.weight(1f).testTag("right")) {
                TodoDetailScreen(tasks.first { it.id == selected }, check)
            }
        }
    }
}

@Composable
fun TodoDetailScreen(task: TodoItem, check: (Int) -> Unit, back: (() -> Unit)? = null) {
    Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)) {
        if (back != null) OutlinedButton(onClick = back) { Text("Назад") }
        Surface(color = MaterialTheme.colorScheme.primary, shape = MaterialTheme.shapes.large) {
            Column(Modifier.fillMaxWidth().padding(22.dp)) {
                Text("ПЕРЕД ВЫХОДОМ", color = MaterialTheme.colorScheme.secondaryContainer,
                    style = MaterialTheme.typography.labelSmall)
                Text(task.title, style = MaterialTheme.typography.headlineLarge)
            }
        }
        Text(task.description, style = MaterialTheme.typography.bodyLarge)
        HorizontalDivider()
        Text(if (task.isCompleted) "Готово" else "Нужно сделать",
            style = MaterialTheme.typography.titleMedium)
        Button(onClick = { check(task.id) }, shape = MaterialTheme.shapes.medium) {
            Text(if (task.isCompleted) "Вернуть в список дел" else "Отметить готовым")
        }
    }
}
