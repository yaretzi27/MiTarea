package com.cyls.mitarea.domain.model

data class Task(
    val id: Int = 0,
    val title: String,
    val isCompleted: Boolean = false
)