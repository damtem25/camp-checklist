package com.example.todolist.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.todolist.presentation.ui.screen.*
import com.example.todolist.presentation.viewmodel.*

@Composable
fun CampNav(width: WindowWidthSizeClass, pack: PackViewModel, water: WaterViewModel) {
    val navController = rememberNavController()
    val tasks by pack.tasks.collectAsState()
    val bottles by water.bottles.collectAsState()
    val back: () -> Unit = { navController.popBackStack() }
    Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        NavHost(navController, startDestination = "Home",
            modifier = Modifier.safeDrawingPadding().padding(16.dp)) {
            composable("Home") {
                TodoListScreen(width, tasks, bottles, water::add, water::clear,
                    pack::check, { id -> navController.navigate("Task/$id") },
                    guide = { navController.navigate("Details") })
            }
            composable("Details") { Equipment(back) }
            composable("Task/{id}", arguments = listOf(
                navArgument("id") { type = NavType.IntType }
            )) { entry ->
                val selected = entry.arguments?.getInt("id")
                tasks.find { it.id == selected }?.let {
                    TodoDetailScreen(it, pack::check, back)
                }
            }
        }
    }
}
