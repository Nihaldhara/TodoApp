package com.nihaldhara.todoapp.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nihaldhara.todoapp.models.TodoItem

@Composable
fun SimpleTodoCardsList(todoItems: List<TodoItem>) {
    val listState = rememberLazyListState()

    LazyColumn(
        state = listState,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items(
            todoItems,
            key = { it.id }
        ) { todo ->

            Box(modifier = Modifier.animateItem()) {
                SimpleTodoCard(
                    Modifier.padding(horizontal = 16.dp),
                    todo = todo
                )
            }
        }
    }
}