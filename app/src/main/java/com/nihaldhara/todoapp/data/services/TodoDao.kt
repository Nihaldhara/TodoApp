package com.nihaldhara.todoapp.data.services

import androidx.room3.*
import com.nihaldhara.todoapp.data.entities.TodoItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TodoDao {

    @Query("SELECT * FROM todo_items ORDER BY id DESC")
    fun getAll(): Flow<List<TodoItemEntity>>

    @Query("SELECT * FROM todo_items WHERE id = :id")
    suspend fun getById(id: Int): TodoItemEntity?

    @Insert
    suspend fun insert(item: TodoItemEntity): Long

    @Update
    suspend fun update(item: TodoItemEntity)

    @Delete
    suspend fun delete(item: TodoItemEntity)
}