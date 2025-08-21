package com.example.internship_tasks.ui.login.students_exam_preparation_system.view
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.internship_tasks.databinding.ActivityResultBinding
import com.example.internship_tasks.ui.login.students_exam_preparation_system.model.Report
import com.google.gson.Gson

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Setup view binding
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Retrieve the Report from intent
        val reportJson = intent.getStringExtra("report")
        if (reportJson != null) {
            val report = Gson().fromJson(reportJson, Report::class.java)

            // Display result using view binding
            binding.tvType.text = "Exam Type: ${report.examType.name}"
            binding.tvScore.text = "Score: ${report.totalScore} / ${report.maxScore}"
            binding.tvComment.text = "Feedback: ${report.comments}"
        } else {
            binding.tvType.text = "No report data available."
        }
    }
}
