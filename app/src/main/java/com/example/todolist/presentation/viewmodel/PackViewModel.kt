package com.example.todolist.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolist.domain.usecase.*
import kotlinx.coroutines.launch

class PackViewModel(
    read: GetTodosUseCase,
    private val change: ToggleTodoUseCase
) : ViewModel() {
    val tasks = read.changes

    fun check(id: Int) {
        viewModelScope.launch { change(id) }
    }
}
