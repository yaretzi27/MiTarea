package com.cyls.mitarea.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cyls.mitarea.domain.model.Task
import com.cyls.mitarea.domain.repository.TaskRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskViewModel @Inject constructor(
    private val repository: TaskRepository
) : ViewModel() {

    val tareas: StateFlow<List<Task>> = repository.obtenerTareas()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    fun toggleTarea(task: Task) {
        viewModelScope.launch {
            repository.actualizarTarea(task.copy(isCompleted = !task.isCompleted))
        }
    }

    fun agregarTarea(title: String) {
        if (title.trim().isEmpty()) return
        viewModelScope.launch {
            repository.insertarTarea(Task(title = title.trim()))
        }
    }

    fun eliminarTarea(task: Task) {
        viewModelScope.launch {
            repository.eliminarTarea(task)
        }
    }
}