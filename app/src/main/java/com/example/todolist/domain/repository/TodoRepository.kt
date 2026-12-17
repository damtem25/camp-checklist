package com.example.todolist.domain.repository

import com.example.todolist.domain.model.TodoItem
import kotlinx.coroutines.flow.StateFlow

interface TodoRepository {
    val tasks: StateFlow<List<TodoItem>>
    suspend fun getTodos(): List<TodoItem>
    suspend fun toggleTodo(id: Int)
}
