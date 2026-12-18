package com.nihaldhara.todoapp.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.nihaldhara.todoapp.R
import com.nihaldhara.todoapp.ui.theme.backgroundDark
import com.nihaldhara.todoapp.ui.theme.tertiaryDark

@Composable
fun AddTodoInput(
    taskInput: String,
    onTaskInputChange: (String) -> Unit,
    onAddTodoClicked: (String) -> Unit) {

    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current

    Row(
        modifier = Modifier
            .padding(32.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,




        ) {
        TextField(
            modifier = Modifier
                .fillMaxWidth()
                .border(width = 2.dp, color = Color.Black, shape = RoundedCornerShape(12.dp)),
                        value = taskInput,
            onValueChange = { onTaskInputChange(it) },
            shape = RoundedCornerShape(
                topStart = 16.dp,
                topEnd = 16.dp,
                bottomStart = 16.dp,
                bottomEnd = 16.dp),
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent,
                errorIndicatorColor = Color.Transparent
                ),
            label = { Text("New Task") },
            trailingIcon = {
                IconButton(
                    modifier = Modifier.padding(8.dp),
                    onClick = {
                        if (taskInput != "") {
                            onAddTodoClicked(taskInput)
                            onTaskInputChange("")
                            keyboardController?.hide()
                            focusManager.clearFocus()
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

            )


    }
}
