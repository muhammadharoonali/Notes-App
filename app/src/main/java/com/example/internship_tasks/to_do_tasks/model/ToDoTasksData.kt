package com.example.internship_tasks.to_do_tasks.model

import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity
data class ToDoTasksData(
    @PrimaryKey(autoGenerate = true)
    val taskId: Int,
    val taskName: String,
    val taskImp: String,
)
