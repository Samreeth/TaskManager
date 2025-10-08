package com.example.taskmanager.data.repository

import com.example.taskmanager.data.local.TaskDao
import com.example.taskmanager.data.model.Task
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext


class TaskRepository(private val taskDao: TaskDao) {

    val allTasks: Flow<List<Task>> = taskDao.getAllTasks()

    suspend fun insertTask(task: Task) = withContext(Dispatchers.IO) {
        taskDao.insertTask(task)
    }

    suspend fun updateTask(task: Task) = withContext(Dispatchers.IO) {
        taskDao.updateTask(task)
    }

    suspend fun deleteTask(task: Task) = withContext(Dispatchers.IO) {
        taskDao.deleteTask(task)
    }

    suspend fun toggleTaskCompletion(task: Task) = withContext(Dispatchers.IO) {
        val updatedTask = task.copy(isCompleted = !task.isCompleted)
        taskDao.updateTask(updatedTask)
    }

    suspend fun getTaskById(taskId: Int): Task? = withContext(Dispatchers.IO) {
        taskDao.getTaskById(taskId)
    }

    suspend fun deleteAllTasks() = withContext(Dispatchers.IO) {
        taskDao.deleteAllTasks()
    }

    // Background computation example
    suspend fun calculateTaskStats(): TaskStats = withContext(Dispatchers.Default) {
        val completed = taskDao.getCompletedTaskCount()
        val total = taskDao.getTotalTaskCount()
        val percentage = if (total > 0) (completed * 100) / total else 0
        TaskStats(total, completed, percentage)
    }
}

data class TaskStats(
    val totalTasks: Int,
    val completedTasks: Int,
    val completionPercentage: Int
)