package com.nihaldhara.todoapp.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nihaldhara.todoapp.data.repositories.TodoRepository
import com.nihaldhara.todoapp.models.TodoItem
import com.nihaldhara.todoapp.utils.enums.TodoFilter
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MainPageUiState(
    val todoItems: List<TodoItem> = emptyList(),
    val taskInput: String = "",
    val filter: TodoFilter = TodoFilter.ALL
) {
    val filteredTodoItems: List<TodoItem>
        get() = when (filter) {
            TodoFilter.ACTIVE -> todoItems.filter { !it.state }
            TodoFilter.COMPLETED -> todoItems.filter { it.state }
            else -> todoItems
        }
}

@HiltViewModel
class MainPageViewmodel @Inject constructor(
    private val todoRepository: TodoRepository
) : ViewModel() {
    // Expose screen UI state.
    private val _uiState = MutableStateFlow(MainPageUiState())
    val uiState: StateFlow<MainPageUiState> = _uiState.asStateFlow()

    // Handle business logic.
    init {
        viewModelScope.launch {
            todoRepository.todos.collect { todos ->
                _uiState.update {
                    it.copy(todoItems = todos)
                }
            }
        }
    }

    fun onTaskInputChange(value: String) {
        _uiState.update {
            it.copy(taskInput = value)
        }
    }

    fun onFilterChange(value: TodoFilter) {
        _uiState.update {
            it.copy(filter = value)
        }
    }

    fun addTodo(name: String) {
        viewModelScope.launch {
            todoRepository.insert(
                TodoItem(
                    name = name,
                    state = false
                )
            )
        }
    }

    fun deleteTodo(id: Int) {
        viewModelScope.launch {
            todoRepository.delete(id)
        }
    }

    fun changeTodoState(todo: TodoItem, state: Boolean) {
        viewModelScope.launch {
            todoRepository.update(
                todo.copy(state = state)
            )
        }
    }
}