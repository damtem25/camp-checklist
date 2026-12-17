package com.example.todolist.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel

class WaterViewModel(private val saved: SavedStateHandle) : ViewModel() {
    val bottles = saved.getStateFlow("bottles", 0)

    fun add() { saved["bottles"] = bottles.value + 1 }
    fun clear() { saved["bottles"] = 0 }
}
