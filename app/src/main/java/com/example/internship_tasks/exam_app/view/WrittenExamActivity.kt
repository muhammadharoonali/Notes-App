package com.example.internship_tasks.exam_app.view
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.internship_tasks.databinding.ActivityWrittenExamBinding
class WrittenExamActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWrittenExamBinding

    private val correctAnswers = listOf(
        "kotlin programming language",
        "android uses components like activities"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityWrittenExamBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.submitBtn.setOnClickListener {
            val userAnswers = listOf(
                binding.answer1.text.toString().trim().lowercase(),
                binding.answer2.text.toString().trim().lowercase()
            )
            if (userAnswers.any({it.isNotBlank()})) {

                var score = 0
                for (i in correctAnswers.indices) {
                    if (userAnswers[i] == correctAnswers[i]) {
                        score += 10
                    }
                }


                binding.resultText.text = "Your Score: $score / 20"
                val intent   = Intent(this, QuizExamActivity::class.java)
                startActivity(intent)
            }
            else{
                Toast.makeText(this, "Answer the given questions", Toast.LENGTH_LONG).show()
            }

        }
    }
}
