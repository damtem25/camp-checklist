package com.example.todolist

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.windowsizeclass.*
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.repository.PackRepository
import com.example.todolist.domain.usecase.*
import com.example.todolist.navigation.CampNav
import com.example.todolist.presentation.viewmodel.*
import com.example.todolist.ui.theme.TrailTheme

class MainActivity : ComponentActivity() {
    private val water: WaterViewModel by viewModels()
    private val pack: PackViewModel by viewModels {
        val assets = application.assets
        viewModelFactory {
            initializer {
                val data = TodoJsonDataSource { assets.open("todos.json").reader() }
                val repository = PackRepository(data)
                PackViewModel(GetTodosUseCase(repository), ToggleTodoUseCase(repository))
            }
        }
    }

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")
        setContent {
            val width = calculateWindowSizeClass(this).widthSizeClass
            TrailTheme { CampNav(width, pack, water) }
        }
    }
    override fun onStart() { super.onStart(); Log.d(TAG, "onStart") }
    override fun onResume() { super.onResume(); Log.d(TAG, "onResume") }
    override fun onPause() { Log.d(TAG, "onPause"); super.onPause() }
    override fun onStop() { Log.d(TAG, "onStop"); super.onStop() }
    override fun onDestroy() { Log.d(TAG, "onDestroy"); super.onDestroy() }

    companion object { const val TAG = "CampActivity" }
}
