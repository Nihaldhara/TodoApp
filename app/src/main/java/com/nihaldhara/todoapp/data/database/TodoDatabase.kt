package com.nihaldhara.todoapp.data.database

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.nihaldhara.todoapp.data.services.TodoDao
import com.nihaldhara.todoapp.data.entities.TodoItemEntity

@Database(
    entities = [TodoItemEntity::class],
    version = 1,
    exportSchema = false
)
abstract class TodoDatabase : RoomDatabase() {

    abstract fun todoDao(): TodoDao
}