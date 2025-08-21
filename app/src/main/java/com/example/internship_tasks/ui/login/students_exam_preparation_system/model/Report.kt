package com.example.internship_tasks.ui.login.students_exam_preparation_system.model

data class Report(
    val totalScore: Int,
    val maxScore: Int,
    val examType: ExamType,
    val comments: String
)
