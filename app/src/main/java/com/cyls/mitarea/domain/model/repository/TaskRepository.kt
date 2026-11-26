package com.cyls.mitarea.domain.repository

import com.cyls.mitarea.domain.model.Task
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    fun obtenerTareas(): Flow<List<Task>>
    suspend fun insertarTarea(task: Task)
    suspend fun actualizarTarea(task: Task)
    suspend fun eliminarTarea(task: Task)
}