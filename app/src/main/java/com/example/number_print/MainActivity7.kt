package com.example.number_print

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.number_print.databinding.ActivityMain7Binding

class MainActivity7 : AppCompatActivity() {
    private lateinit var binding : ActivityMain7Binding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMain7Binding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.checkLength.setOnClickListener{
            val inputCheck = binding.inputText.text.toString()
            val input = inputCheck.length
            Toast.makeText(this, input.toString(),Toast.LENGTH_LONG).show()
        }
        binding.nextApp.setOnClickListener {
            intent = Intent(this, MainActivity8::class.java)
            startActivity(intent)
        }


    }

}