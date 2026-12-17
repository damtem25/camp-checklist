package com.example.todolist.domain.usecase

import com.example.todolist.domain.repository.TodoRepository

class GetTodosUseCase(private val store: TodoRepository) {
    val changes get() = store.tasks
    suspend operator fun invoke() = store.getTodos()
}
