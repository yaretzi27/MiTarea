package com.cyls.mitarea.data.mapper

import com.cyls.mitarea.data.database.entity.TaskEntity
import com.cyls.mitarea.domain.model.Task

fun TaskEntity.toDomain(): Task = Task(id, title, isCompleted)
fun Task.toEntity(): TaskEntity = TaskEntity(id, title, isCompleted)