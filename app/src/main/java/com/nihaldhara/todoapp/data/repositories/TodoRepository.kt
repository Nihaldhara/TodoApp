package com.nihaldhara.todoapp.data.repositories

import com.nihaldhara.todoapp.data.services.TodoDao
import com.nihaldhara.todoapp.data.entities.TodoItemEntity
import com.nihaldhara.todoapp.models.TodoItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TodoRepository @Inject constructor(
    private val dao: TodoDao
) {

    val todos: Flow<List<TodoItem>> =
        dao.getAll().map { entities ->
            entities.map { it.toModel() }
        }

    suspend fun getById(id: Int): TodoItem? {
        return dao.getById(id)?.toModel()
    }

    suspend fun insert(todo: TodoItem) {
        dao.insert(TodoItemEntity.fromModel(todo))
    }

    suspend fun update(todo: TodoItem) {
        dao.update(TodoItemEntity.fromModel(todo))
    }

    suspend fun delete(id: Int) {
        val existing = dao.getById(id) ?: return

        dao.delete(existing)
    }
}