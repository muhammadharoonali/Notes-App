package com.example.number_print

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.number_print.databinding.ActivityMain2Binding
import com.example.number_print.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        evenPrint()
        binding.nextApp.setOnClickListener{
            val intent = Intent(this, MainActivity2::class.java)
            startActivity(intent)
        }
    }
    var result = ""
    fun evenPrint() {
        for (i in 10 downTo 1) {
            if (i % 2 == 0) {
                result += "$i\n"

            }
        }
        binding.printNumber.text = result
    }
}