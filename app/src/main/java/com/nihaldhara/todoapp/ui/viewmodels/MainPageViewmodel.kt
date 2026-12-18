package com.nihaldhara.todoapp.ui.viewmodels

import android.R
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
    val filter: TodoFilter = TodoFilter.ALL,
    val darkTheme: Boolean = true
) {
    val filteredTodoItems: List<TodoItem>
        get() = when (filter) {
            TodoFilter.ACTIVE -> {
                // TODO EXERCICE 3 : ne garder que les tâches actives.
                todoItems.filter {!it.state}
            }
            TodoFilter.COMPLETED -> {
                // TODO EXERCICE 3 : ne garder que les tâches complétées.
                todoItems.filter {it.state}
            }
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

    /** Exercice 1 : ajouter des tâches.
     * La méthode addTodo est appelée à chaque fois que l'utilisateur appuie sur le bouton "+" pour ajouter une nouvelle tâche.
     * Le paramètre `name` correspond au texte que l'utilisateur a entré dans le champ d'écriture.
     */
    fun addTodo(name: String) {
        viewModelScope.launch {
            // TODO EXERCICE 1 : créer un nouveau `TodoItem` qui contient le nom reçu en paramètre et qui est initialisé en tant que tâche active.
             val newItem = TodoItem(name = name, state =  false)
            todoRepository.insert(newItem)
        }
    }

    fun changeTodoName(todo: TodoItem, newname: String) {
        // La case à cocher fournit l'état demandé. On ignore un événement identique
        // à l'état actuel, puis on apprend à calculer le nouvel état à partir de l'ancien.
        if (newname == todo.name) return
        viewModelScope.launch {
            todoRepository.update(todo.copy(name = newname))
        }

    }

    /** Exercice 2 : isoler la manipulation du booléen.
     * La fonction getNewTodoState est appelée à chaque fois que l'utilisateur coche ou décoche une case de tâche.
     * Le paramètre `currentState` correspond à l'état actuel de la tâche, avant que l'utilisateur clique sur la case à cocher.
     */
    private fun getNewTodoState(currentState: Boolean): Boolean {
        // TODO EXERCICE 2 : renvoyer l'inverse de la valeur reçue.
        return !currentState
        }

    fun changeTodoState(todo: TodoItem, state: Boolean) {
        // La case à cocher fournit l'état demandé. On ignore un événement identique
        // à l'état actuel, puis on apprend à calculer le nouvel état à partir de l'ancien.
        if (state == todo.state) return
        viewModelScope.launch {
            todoRepository.update(todo.copy(state = getNewTodoState(todo.state)))
        }

    }

    fun deleteTodo(id: Int) {
        viewModelScope.launch {
            todoRepository.delete(id)
        }
    }
}