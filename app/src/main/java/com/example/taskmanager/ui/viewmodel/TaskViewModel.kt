package com.example.taskmanager.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.taskmanager.data.model.Task
import com.example.taskmanager.data.repository.TaskRepository
import com.example.taskmanager.data.repository.TaskStats
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class TaskViewModel(private val repository: TaskRepository) : ViewModel() {

    // State for tasks list
    val tasks: StateFlow<List<Task>> = repository.allTasks
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // State for UI events
    private val _uiState = MutableStateFlow(TaskUiState())
    val uiState: StateFlow<TaskUiState> = _uiState.asStateFlow()

    // State for task statistics
    private val _taskStats = MutableStateFlow<TaskStats?>(null)
    val taskStats: StateFlow<TaskStats?> = _taskStats.asStateFlow()

    fun addTask(title: String, description: String) {
        if (title.isBlank()) {
            _uiState.value = _uiState.value.copy(error = "Title cannot be empty")
            return
        }

        viewModelScope.launch {
            try {
                val task = Task(
                    title = title.trim(),
                    description = description.trim(),
                    createdTime = System.currentTimeMillis(),
                    isCompleted = false
                )
                repository.insertTask(task)
                _uiState.value = _uiState.value.copy(
                    taskAdded = true,
                    error = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = "Failed to add task: ${e.message}"
                )
            }
        }
    }

    fun toggleTaskCompletion(task: Task) {
        viewModelScope.launch {
            try {
                repository.toggleTaskCompletion(task)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = "Failed to update task: ${e.message}"
                )
            }
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            try {
                repository.deleteTask(task)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = "Failed to delete task: ${e.message}"
                )
            }
        }
    }

    fun calculateStatistics() {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isCalculatingStats = true)
                // Simulate some heavy computation
                kotlinx.coroutines.delay(1000)
                val stats = repository.calculateTaskStats()
                _taskStats.value = stats
                _uiState.value = _uiState.value.copy(isCalculatingStats = false)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isCalculatingStats = false,
                    error = "Failed to calculate stats: ${e.message}"
                )
            }
        }
    }

    fun resetTaskAddedState() {
        _uiState.value = _uiState.value.copy(taskAdded = false)
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

data class TaskUiState(
    val taskAdded: Boolean = false,
    val error: String? = null,
    val isCalculatingStats: Boolean = false
)