package com.example.internship_tasks.ui.login.students_exam_preparation_system.model

object ScoringLogic {
    fun scoreMultipleChoice(answers: Map<Int, String>, questions: List<Question>): Int {
        return questions.count { q ->
            q.type == ExamType.MULTIPLE_CHOICE && answers[q.id] == q.correctAnswer
        }
    }

    fun scoreWritten(answers: Map<Int, String>): Int {

        return answers.size * 5  // Assume 5 points per answer
    }

    fun scorePractical(results: Map<Int, Boolean>): Int {
        return results.count { it.value } * 10
    }
}
