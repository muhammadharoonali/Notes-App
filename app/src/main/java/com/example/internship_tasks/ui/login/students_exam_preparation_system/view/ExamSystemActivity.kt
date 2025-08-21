package com.example.internship_tasks.ui.login.students_exam_preparation_system.view
import com.example.internship_tasks.databinding.ActivityExamSystemBinding
import com.example.internship_tasks.ui.login.students_exam_preparation_system.model.ExamType
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity


class ExamSystemActivity : AppCompatActivity() {

    private lateinit var binding: ActivityExamSystemBinding  // binding reference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate binding
        binding = ActivityExamSystemBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup buttons using binding
        binding.btnMcqs.setOnClickListener {
            openExam(ExamType.MULTIPLE_CHOICE)
        }

        binding.btnWritten.setOnClickListener {
            openExam(ExamType.WRITTEN)
        }

        binding.btnPractical.setOnClickListener {
            openExam(ExamType.PRACTICAL)
        }
    }
    private fun openExam(type: ExamType) {
        val intent = Intent(this, ExamActivity::class.java)
        intent.putExtra("examType", type.name)
        startActivity(intent)
    }
}

