package com.example.todolist.data.local

import com.example.todolist.data.model.TodoItemDto
import com.google.gson.Gson
import java.io.Reader

class TodoJsonDataSource(private val reader: () -> Reader) {
    fun load() = reader().use { input ->
        val records = Gson().fromJson(input, Array<TodoItemDto>::class.java)
        require(records.distinctBy { it.id }.size == records.size)
        records.map { it.task() }
    }
}
