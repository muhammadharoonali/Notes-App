package com.example.internship_tasks.ui.login.students_exam_preparation_system.model

data class Question(
    val id: Int,
    val questionText: String,
    val options: List<String> = listOf(),  // For MCQs
    val correctAnswer: String,
    val type: ExamType
)
