package com.example.number_print
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.number_print.Model.Student
import com.example.number_print.databinding.ActivityMain8Binding


class MainActivity8 : AppCompatActivity() {
    private lateinit var binding : ActivityMain8Binding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMain8Binding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.showResult.setOnClickListener {
            val marks1 = binding.subject1Input.text.toString().toIntOrNull() ?: 0
            val marks2 = binding.subject2Input.text.toString().toIntOrNull() ?: 0
            val marks3 = binding.subject3Input.text.toString().toIntOrNull() ?: 0
            val student1 = Student(marks1, marks2, marks3)
            val averageScore = student1.average()
            val result = if (student1.isPass()) {

                "pass"
            } else

                "fail"
//

            binding.resultView.text = "Average: $averageScore\nresult: $result"
        }
binding.next.setOnClickListener {
    val intent = Intent(this, MainActivity9::class.java)
    startActivity(intent)
}
    }
}
