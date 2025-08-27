package com.ru.app.kubik.lesson3_m12

import android.app.Application
import androidx.room.Room
import com.ru.app.kubik.lesson3_m12.data.AppDatabase

class App : Application() {

    companion object {
        lateinit var db: AppDatabase
    }

    override fun onCreate() {
        super.onCreate()
        db = Room.databaseBuilder(applicationContext, AppDatabase::class.java, "database")
            .allowMainThreadQueries().build()
    }
}