package com.nihaldhara.todoapp

import android.app.Application
import androidx.room3.Room
import com.nihaldhara.todoapp.data.database.TodoDatabase
import com.nihaldhara.todoapp.data.repositories.TodoRepository
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class TodoApplication : Application() {

    val database: TodoDatabase by lazy {
        Room.databaseBuilder(
            applicationContext,
            TodoDatabase::class.java,
            "todo_database"
        ).build()
    }

    val repository: TodoRepository by lazy {
        TodoRepository(database.todoDao())
    }
}