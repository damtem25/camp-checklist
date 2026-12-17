package com.example.todolist

import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.repository.PackRepository
import com.example.todolist.domain.usecase.*
import java.io.File
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test

class PackRulesTest {
    private val source = TodoJsonDataSource { File("src/main/assets/todos.json").reader() }
    private val store = PackRepository(source)
    private val read = GetTodosUseCase(store)
    private val toggle = ToggleTodoUseCase(store)

    @Test fun loadChecklist() = runBlocking {
        val tasks = read()
        assertEquals(3, tasks.size)
        assertEquals(listOf(11, 24, 38), tasks.map { it.id })
        assertEquals(1, tasks.count { it.isCompleted })
    }

    @Test fun toggleById() = runBlocking {
        val original = read()
        toggle(24)
        assertEquals(original[1].copy(isCompleted = true), read()[1])
        assertEquals(original.filter { it.id != 24 }, read().filter { it.id != 24 })
        toggle(24)
        assertEquals(original, read())
    }

    @Test fun unknownIdLeavesListIntact() = runBlocking {
        val before = read()
        toggle(404)
        assertEquals(before, read())
    }
}
