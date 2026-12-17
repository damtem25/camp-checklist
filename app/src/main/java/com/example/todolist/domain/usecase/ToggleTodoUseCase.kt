package com.example.todolist.domain.usecase

import com.example.todolist.domain.repository.TodoRepository

class ToggleTodoUseCase(private val store: TodoRepository) {
    suspend operator fun invoke(id: Int) = store.toggleTodo(id)
}
