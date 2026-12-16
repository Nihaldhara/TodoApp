package com.nihaldhara.todoapp.data.entities

import androidx.room3.Entity
import androidx.room3.PrimaryKey
import com.nihaldhara.todoapp.models.TodoItem

@Entity(tableName = "todo_items")
data class TodoItemEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val name: String,
    val state: Boolean
) {
    fun toModel() = TodoItem(
        id = id,
        name = name,
        state = state
    )

    companion object {
        fun fromModel(model: TodoItem) = TodoItemEntity(
            id = model.id,
            name = model.name,
            state = model.state
        )
    }
}
