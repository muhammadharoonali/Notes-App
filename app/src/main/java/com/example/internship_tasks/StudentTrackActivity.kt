package com.example.internship_tasks
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.internship_tasks.Model.Student
import com.example.internship_tasks.databinding.ActivityStudentMarksTrackBinding
class StudentTrackActivity : AppCompatActivity() {
    private lateinit var binding : ActivityStudentMarksTrackBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStudentMarksTrackBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.next.setOnClickListener {
            val intent = Intent(this, FindRectangleActivity::class.java)
            startActivity(intent)
        }
        binding.showResult.setOnClickListener {
            val marks1Text = binding.subject1Input.text.toString()
            val marks2Text = binding.subject2Input.text.toString()
            val marks3Text = binding.subject3Input.text.toString()
            val marks1 = marks1Text.toIntOrNull()
            val marks2 = marks2Text.toIntOrNull()
            val marks3 = marks3Text.toIntOrNull()
            if (marks1 != null && marks2 != null && marks3 != null)
            {val student1 = Student(marks1, marks2, marks3)
            val averageScore = student1.average()
            val result = if (student1.isPass()) {

                "pass"
            } else

                "fail"


            binding.resultView.text = "Average: $averageScore\nresult: $result"
        }
            else{
                Toast.makeText(this, "Please enter the valid numbers", Toast.LENGTH_SHORT).show()
            }

    }
}}
