package com.cyls.mitarea.data.repository

import com.cyls.mitarea.data.database.dao.TaskDao
import com.cyls.mitarea.data.mapper.toDomain
import com.cyls.mitarea.data.mapper.toEntity
import com.cyls.mitarea.domain.model.Task
import com.cyls.mitarea.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TaskRepositoryImpl @Inject constructor(
    private val dao: TaskDao
) : TaskRepository {
    override fun obtenerTareas(): Flow<List<Task>> {
        return dao.obtenerTareas().map { lista ->
            lista.map { it.toDomain() }
        }
    }
    override suspend fun insertarTarea(task: Task) = dao.insertTask(task.toEntity())
    override suspend fun actualizarTarea(task: Task) = dao.updateTask(task.toEntity())
    override suspend fun eliminarTarea(task: Task) = dao.deleteTask(task.toEntity())
}