package com.example.daycraft

data class Task(
    val id: Int,
    val title: String,
    val date: String = "",
    val time: String = "",
    val isCompleted: Boolean = false
)