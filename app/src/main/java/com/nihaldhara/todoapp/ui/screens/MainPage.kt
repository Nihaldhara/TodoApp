package com.nihaldhara.todoapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nihaldhara.todoapp.R
import com.nihaldhara.todoapp.ui.components.TodoCard
import com.nihaldhara.todoapp.models.TodoItem
import com.nihaldhara.todoapp.ui.components.AddTodoInput
import com.nihaldhara.todoapp.ui.components.FilterChip
import com.nihaldhara.todoapp.ui.components.FilterChipsList
import com.nihaldhara.todoapp.ui.components.SimpleTodoCardsList
import com.nihaldhara.todoapp.ui.components.TodoCardsList
import com.nihaldhara.todoapp.ui.theme.TodoAppTheme
import com.nihaldhara.todoapp.ui.viewmodels.MainPageViewmodel
import com.nihaldhara.todoapp.utils.enums.TodoFilter

@Composable
fun MainPage(
    modifier: Modifier,
    mainPageViewmodel: MainPageViewmodel = hiltViewModel()
) {
    val uiState by mainPageViewmodel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            modifier = Modifier
                .padding(vertical = 64.dp, horizontal = 16.dp)
                .fillMaxWidth(),
            text = "My Todo App",
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center,
            lineHeight = 1.em,
            fontSize = 64.sp,
        )

        AddTodoInput(taskInput = uiState.taskInput, onTaskInputChange = { newInput -> mainPageViewmodel.onTaskInputChange(newInput) }, onAddTodoClicked = { taskInput -> mainPageViewmodel.addTodo(taskInput) })

        FilterChipsList(selectedFilter = uiState.filter, onFilterChange = { newFilter -> mainPageViewmodel.onFilterChange(newFilter) },)

        //TodoCardsList(todoItems = uiState.filteredTodoItems, changeTodoState = { todoItem, state -> mainPageViewmodel.changeTodoState(todoItem, state)}, deleteTodo = { todoId -> mainPageViewmodel.deleteTodo(todoId) })
        SimpleTodoCardsList(todoItems = uiState.todoItems)
    }
}