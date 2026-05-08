package com.example.daycraft

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class TaskViewModel : ViewModel() {

    private var nextId = 0

    var tasks = mutableStateListOf<Task>()
        private set

    fun addTask(title: String, date: String, time: String) {
        tasks.add(
            Task(
                id = nextId++,
                title = title,
                date = date,
                time = time
            )
        )
    }

    fun removeTask(task: Task) {
        tasks.remove(task)
    }

    fun toggleTaskCompletion(task: Task) {
        val index = tasks.indexOf(task)

        if (index != -1) {
            tasks[index] = task.copy(
                isCompleted = !task.isCompleted
            )
        }
    }

    fun updateTask(task: Task, title: String, date: String, time: String) {
        val index = tasks.indexOf(task)

        if (index != -1) {
            tasks[index] = task.copy(
                title = title,
                date = date,
                time = time
            )
        }
    }
}