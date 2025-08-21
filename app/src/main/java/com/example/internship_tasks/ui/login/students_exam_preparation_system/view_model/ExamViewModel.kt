package com.example.internship_tasks.ui.login.students_exam_preparation_system.view_model
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.internship_tasks.ui.login.students_exam_preparation_system.model.ExamType
import com.example.internship_tasks.ui.login.students_exam_preparation_system.model.Question
import com.example.internship_tasks.ui.login.students_exam_preparation_system.model.Report
import com.example.internship_tasks.ui.login.students_exam_preparation_system.model.ScoringLogic

class ExamViewModel : ViewModel() {
    private val _score = MutableLiveData<Report>()
    val score: LiveData<Report> = _score

    fun submitAnswers(
        type: ExamType,
        answers: Map<Int, String>,
        practicalResults: Map<Int, Boolean> = emptyMap(),
        questions: List<Question>
    ) {
        val total: Int
        val max: Int
        val comments: String

        when (type) {
            ExamType.MULTIPLE_CHOICE -> {
                total = ScoringLogic.scoreMultipleChoice(answers, questions)
                max = questions.count { it.type == ExamType.MULTIPLE_CHOICE }
                comments = "MCQ performance evaluated."
            }
            ExamType.WRITTEN -> {
                total = ScoringLogic.scoreWritten(answers)
                max = questions.count { it.type == ExamType.WRITTEN } * 5
                comments = "Written exam scored."
            }
            ExamType.PRACTICAL -> {
                total = ScoringLogic.scorePractical(practicalResults)
                max = practicalResults.size * 10
                comments = "Practical tasks evaluated."
            }
        }

        _score.value = Report(total, max, type, comments)
    }
}
