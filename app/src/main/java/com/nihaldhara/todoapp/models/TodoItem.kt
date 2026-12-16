package com.nihaldhara.todoapp.models

data class TodoItem(
    val id: Int = 0,
    var name: String,
    var state: Boolean
)