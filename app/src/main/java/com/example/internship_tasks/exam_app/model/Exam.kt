package com.example.internship_tasks.exam_app.model
sealed class Exam(val title: String) {
    abstract fun simulate(): ExamResult
}

data class ExamResult(
    val examTitle: String,
    val score: Int,
    val maxScore: Int,
    val feedback: String
)
