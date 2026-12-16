package com.nihaldhara.todoapp.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.nihaldhara.todoapp.R

@Composable
fun AddTodoInput(taskInput: String, onTaskInputChange: (String) -> Unit, onAddTodoClicked: (String) -> Unit) {
    Row(
        modifier = Modifier.padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        TextField(
            value = taskInput,
            onValueChange = { onTaskInputChange(it) },
            label = { Text("New Task") }
        )
        IconButton(
            modifier = Modifier.padding(8.dp),
            onClick = {
                if (taskInput != "") {
                    onAddTodoClicked(taskInput)
                    onTaskInputChange("")
                }
            }
        ) {
            Icon(
                modifier = Modifier
                    .size(64.dp),
                painter = painterResource(R.drawable.add_circle),
                contentDescription = "Add task icon button"
            )
        }
    }
}