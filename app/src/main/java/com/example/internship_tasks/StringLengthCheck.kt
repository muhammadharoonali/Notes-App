package com.example.internship_tasks

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.internship_tasks.databinding.ActivityCheckStringLengthBinding

class StringLengthCheck : AppCompatActivity() {
    private lateinit var binding : ActivityCheckStringLengthBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCheckStringLengthBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.checkLength.setOnClickListener{
            val inputString = binding.inputText.text.toString()
            if (inputString.isNotEmpty()){
            val inputLength = inputString.length
            Toast.makeText(this, inputLength.toString(),Toast.LENGTH_LONG).show()}
            else
            {
                Toast.makeText(this, "Enter a String", Toast.LENGTH_SHORT).show()
            }
        }
        binding.nextApp.setOnClickListener {
            intent = Intent(this, StudentTrackActivity::class.java)
            startActivity(intent)
        }


    }

}