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

data class Gear(val name: String, val hint: String, val picture: Int)

private val gear = listOf(
    Gear("Рюкзак", "Подтянуть плечевые лямки", R.drawable.pack),
    Gear("Карта", "Убрать в плотный чехол", R.drawable.map),
    Gear("Фонарь", "Проверить заряд", R.drawable.torch),
    Gear("Фляга", "Наполнить перед выходом", R.drawable.bottle),
    Gear("Компас", "Положить в верхний клапан", R.drawable.compass),
    Gear("Кружка", "Закрепить на карабине", R.drawable.mug),
    Gear("Аптечка", "Проверить комплектность", R.drawable.aid),
    Gear("Ланч-бокс", "Закрыть крышку до щелчка", R.drawable.food),
    Gear("Палатка", "Пересчитать колышки и дуги", R.drawable.camp)
)

@Composable
fun Equipment(back: () -> Unit) {
    LazyColumn(Modifier.testTag("guide"), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            TextButton(onClick = back) { Text("Назад") }
            Text("Снаряжение", style = MaterialTheme.typography.headlineLarge)
        }
        items(gear, key = { it.name }) { thing ->
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Surface(color = MaterialTheme.colorScheme.primaryContainer,
                        shape = MaterialTheme.shapes.small) {
                        Image(painterResource(thing.picture), null, Modifier.size(64.dp).padding(5.dp))
                    }
                    Column(Modifier.padding(start = 16.dp)) {
                        Text(thing.name, style = MaterialTheme.typography.titleMedium)
                        Text(thing.hint, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}
