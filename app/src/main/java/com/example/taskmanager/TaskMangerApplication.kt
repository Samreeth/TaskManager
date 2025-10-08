package com.example.taskmanager

import android.app.Application
import com.example.taskmanager.data.local.TaskDatabase
import com.example.taskmanager.data.repository.TaskRepository
class TaskManagerApplication : Application() {

    // Lazy initialization of database
    val database by lazy { TaskDatabase.getDatabase(this) }

    // Repository instance
    val repository by lazy { TaskRepository(database.taskDao()) }

    override fun onCreate() {
        super.onCreate()
        // Add any initialization logic here
    }
}