package com.example.number_print

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.number_print.databinding.ActivityMain9Binding

class MainActivity9 : AppCompatActivity() {
    private lateinit var binding: ActivityMain9Binding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMain9Binding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.rectangles.setOnClickListener{
            val lengthId = binding.length.text.toString().toInt()
            val heightId = binding.height.text.toString().toInt()

            rectangleCheck(lengthId,heightId)

        }
        binding.nextbutton.setOnClickListener {
            val intent = Intent(this, MainActivity10::class.java)
            startActivity(intent)
        }

    }
    fun rectangleCheck(lengthId: Int, heightId: Int) {
        val rectangleResult  = lengthId*heightId
        Toast.makeText(this, rectangleResult.toString(), Toast.LENGTH_SHORT).show()



    }

}
