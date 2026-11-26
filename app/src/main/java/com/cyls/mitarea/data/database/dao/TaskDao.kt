package com.cyls.mitarea.data.database.dao

import androidx.room.*
import com.cyls.mitarea.data.database.entity.TaskEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Insert
    suspend fun insertTask(task: TaskEntity)

    @Update
    suspend fun updateTask(task: TaskEntity)

    @Delete
    suspend fun deleteTask(task: TaskEntity)

    @Query("SELECT * FROM tasks")
    fun obtenerTareas(): Flow<List<TaskEntity>>
}