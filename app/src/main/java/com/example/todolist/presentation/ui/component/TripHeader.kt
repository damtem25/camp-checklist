package com.example.todolist.presentation.ui.component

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

@Composable
fun TripHeader(tasks: List<TodoItem>) {
    val colors = MaterialTheme.colorScheme
    val done = tasks.count { it.isCompleted }
    Surface(shape = MaterialTheme.shapes.large, color = colors.primary) {
        Column(Modifier.fillMaxWidth().padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("ЛЕСНОЕ ОЗЕРО", style = MaterialTheme.typography.labelSmall,
                        color = colors.secondaryContainer)
                    Text("В поход", style = MaterialTheme.typography.headlineLarge)
                    Text("Готово: $done из ${tasks.size}", style = MaterialTheme.typography.bodyMedium)
                }
                Image(painterResource(R.drawable.camp), null, Modifier.size(88.dp))
            }
            Row(Modifier.padding(top = 14.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                repeat(tasks.size) { i ->
                    Box(Modifier.weight(1f).height(6.dp).background(
                        if (i < done) colors.secondaryContainer else colors.onPrimary.copy(alpha = .24f)))
                }
            }
        }
    }
}

@Composable
fun WaterPanel(count: Int, add: () -> Unit, clear: () -> Unit) {
    Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = MaterialTheme.shapes.medium) {
        Column(Modifier.fillMaxWidth().padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(painterResource(R.drawable.bottle), null, Modifier.size(44.dp))
                Column(Modifier.weight(1f)) {
                    Text("Бутылок: $count", style = MaterialTheme.typography.titleMedium)
                    Text("Вода • ${count * 500} мл", style = MaterialTheme.typography.bodyMedium)
                }
                Button(onClick = add, shape = MaterialTheme.shapes.medium) { Text("+ 1") }
            }
            if (count > 0) TextButton(onClick = clear) { Text("Сбросить") }
        }
    }
}
