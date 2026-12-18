package com.nihaldhara.todoapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.fontResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.createFontFamilyResolver
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nihaldhara.todoapp.R
import com.nihaldhara.todoapp.ui.components.AddTodoInput
import com.nihaldhara.todoapp.ui.components.FilterChipsList
import com.nihaldhara.todoapp.ui.components.TodoCardsList
import com.nihaldhara.todoapp.ui.viewmodels.MainPageViewmodel

@Composable
fun MainPage(
    modifier: Modifier,
    mainPageViewmodel: MainPageViewmodel = hiltViewModel(),
    switchTheme: () -> Unit,

) {
    val uiState by mainPageViewmodel.uiState.collectAsStateWithLifecycle()
    val fontax = FontFamily(
        Font(R.font.fontax, FontWeight.Light)

    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
            FloatingActionButton(
                modifier = Modifier
                    .align(Alignment.End)
                    .padding(16.dp),
                onClick = {switchTheme()}
                ) {

                    Icon(painter = painterResource(R.drawable.light_mode),contentDescription = "light mode")
            }


            Text(
                modifier = Modifier
                    .padding(vertical = 64.dp, horizontal = 16.dp)
                    .fillMaxWidth(),
                text = "My Todo App",
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center,
                lineHeight = 1.em,
                fontSize = 64.sp,
                fontFamily = fontax
                )

            AddTodoInput(
                taskInput = uiState.taskInput,
                onTaskInputChange = { newInput -> mainPageViewmodel.onTaskInputChange(newInput) },
                onAddTodoClicked = { taskInput -> mainPageViewmodel.addTodo(taskInput) }

            )

        FilterChipsList(
            selectedFilter = uiState.filter,
            onFilterChange = { newFilter -> mainPageViewmodel.onFilterChange(newFilter) }
        )


         TodoCardsList(
             todoItems = uiState.filteredTodoItems,
             changeTodoState = { todoItem, state ->
                 mainPageViewmodel.changeTodoState(
                     todoItem,
                     state
                 )
             },
             deleteTodo = { todoId -> mainPageViewmodel.deleteTodo(todoId) },
             onSaveName = {todo, newname -> mainPageViewmodel.changeTodoName( todo, newname)}
         )


    }}
