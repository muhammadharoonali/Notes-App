package com.example.internship_tasks.ui.login.students_exam_preparation_system.view

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.internship_tasks.databinding.ActivityExamActvityBinding
import com.example.internship_tasks.ui.login.students_exam_preparation_system.model.ExamType
import com.example.internship_tasks.ui.login.students_exam_preparation_system.model.Question
import com.example.internship_tasks.ui.login.students_exam_preparation_system.model.Report
import com.example.internship_tasks.ui.login.students_exam_preparation_system.model.ScoringLogic
import com.google.gson.Gson

class ExamActivity : AppCompatActivity() {

    private lateinit var binding: ActivityExamActvityBinding
    private lateinit var examType: ExamType
    private lateinit var questions: List<Question>

    // Store dynamic inputs
    private val answers = mutableMapOf<Int, String>()
    private val practicalResults = mutableMapOf<Int, Boolean>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityExamActvityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get exam type
        examType = ExamType.valueOf(intent.getStringExtra("examType") ?: "MULTIPLE_CHOICE")
        binding.tvExamTitle.text = "Exam: ${examType.name}"

        // Load sample questions
        questions = getSampleQuestions(examType)

        // Build UI dynamically
        buildQuestionInputs()

        // Handle submission
        binding.btnSubmit.setOnClickListener {
            collectAnswers()
            val report = calculateReport()
            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("report", Gson().toJson(report))
            startActivity(intent)
            finish()
        }
    }

    private fun buildQuestionInputs() {
        val container = binding.questionContainer

        for (question in questions) {
            val questionView = TextView(this).apply {
                text = question.questionText
                textSize = 16f
                setPadding(0, 16, 0, 8)
            }
            container.addView(questionView)

            when (examType) {
                ExamType.MULTIPLE_CHOICE -> {
                    val radioGroup = RadioGroup(this)
                    question.options.forEach { option ->
                        val radioButton = RadioButton(this).apply {
                            text = option
                        }
                        radioGroup.addView(radioButton)
                    }
                    radioGroup.tag = question.id
                    container.addView(radioGroup)
                }

                ExamType.WRITTEN -> {
                    val editText = EditText(this).apply {
                        hint = "Your answer"
                        tag = question.id
                    }
                    container.addView(editText)
                }

                ExamType.PRACTICAL -> {
                    val checkBox = CheckBox(this).apply {
                        text = "Task completed"
                        tag = question.id
                    }
                    container.addView(checkBox)
                }
            }
        }
    }

    private fun collectAnswers() {
        for (question in questions) {
            when (examType) {
                ExamType.MULTIPLE_CHOICE -> {
                    val radioGroup = binding.questionContainer.findViewWithTag<RadioGroup>(question.id)
                    val selectedId = radioGroup?.checkedRadioButtonId
                    val selectedButton = selectedId?.let { findViewById<RadioButton>(it) }
                    val answer = selectedButton?.text?.toString() ?: ""
                    answers[question.id] = answer
                }

                ExamType.WRITTEN -> {
                    val editText = binding.questionContainer.findViewWithTag<EditText>(question.id)
                    val answer = editText?.text?.toString() ?: ""
                    answers[question.id] = answer
                }

                ExamType.PRACTICAL -> {
                    val checkBox = binding.questionContainer.findViewWithTag<CheckBox>(question.id)
                    practicalResults[question.id] = checkBox?.isChecked == true
                }
            }
        }
    }

    private fun calculateReport(): Report {
        val total: Int
        val max: Int
        val comment: String

        when (examType) {
            ExamType.MULTIPLE_CHOICE -> {
                total = ScoringLogic.scoreMultipleChoice(answers, questions)
                max = questions.size
                comment = "MCQ evaluation complete."
            }

            ExamType.WRITTEN -> {
                total = ScoringLogic.scoreWritten(answers)
                max = questions.size * 5
                comment = "Written exam evaluated."
            }

            ExamType.PRACTICAL -> {
                total = ScoringLogic.scorePractical(practicalResults)
                max = questions.size * 10
                comment = "Practical assessment completed."
            }
        }

        return Report(total, max, examType, comment)
    }

    private fun getSampleQuestions(type: ExamType): List<Question> {
        return when (type) {
            ExamType.MULTIPLE_CHOICE -> listOf(
                Question(1, "What is the capital of France?", listOf("Paris", "London", "Berlin"), "Paris", ExamType.MULTIPLE_CHOICE)
            )
            ExamType.WRITTEN -> listOf(
                Question(2, "Explain Newton's First Law of Motion.", emptyList(), "Any", ExamType.WRITTEN)
            )
            ExamType.PRACTICAL -> listOf(
                Question(3, "Build a calculator app", emptyList(), "done", ExamType.PRACTICAL)
            )
        }
    }
}
