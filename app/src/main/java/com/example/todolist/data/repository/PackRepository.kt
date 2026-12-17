package com.example.todolist.data.repository

import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.domain.repository.TodoRepository
import kotlinx.coroutines.flow.*

class PackRepository(source: TodoJsonDataSource) : TodoRepository {
    private val current = MutableStateFlow(source.load())
    override val tasks = current.asStateFlow()
    override suspend fun getTodos() = tasks.value

    override suspend fun toggleTodo(id: Int) {
        current.update { list ->
            list.map { item ->
                if (item.id != id) item
                else item.copy(isCompleted = !item.isCompleted)
            }
        }
    }
}
