package com.example.internship_tasks.exam_app.view
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.internship_tasks.R
import com.example.internship_tasks.databinding.ActivityQuizExamBinding
class QuizExamActivity : AppCompatActivity() {

    private lateinit var binding: ActivityQuizExamBinding

    private val correctAnswers = mapOf(
        R.id.q1_opt1 to true,
        R.id.q2_opt1 to true
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityQuizExamBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.submitBtn.setOnClickListener {
            var score = 0
            val selectedQ1 = binding.optionsQ1.checkedRadioButtonId
            val selectedQ2 = binding.optionsQ2.checkedRadioButtonId
            if (correctAnswers[selectedQ1] == true) score += 5
            if (correctAnswers[selectedQ2] == true) score += 5
            binding.resultText.text = "Your Score: $score / 10"
        }
    }
}
