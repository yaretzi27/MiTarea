package com.cyls.mitarea.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.cyls.mitarea.data.database.dao.TaskDao
import com.cyls.mitarea.data.database.entity.TaskEntity

@Database(entities = [TaskEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao
}