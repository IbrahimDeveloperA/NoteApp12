package com.ru.app.kubik.lesson3_m12.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.ru.app.kubik.lesson3_m12.data.dao.TaskDao
import com.ru.app.kubik.lesson3_m12.data.models.TaskModel

@Database(entities = [TaskModel::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao
}