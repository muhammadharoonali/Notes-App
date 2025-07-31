package com.example.number_print
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.number_print.databinding.ActivityMain2Binding

class MainActivity2 : AppCompatActivity() {
    private lateinit var binding: ActivityMain2Binding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMain2Binding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.isPrime.setOnClickListener {
            val inputNumber = binding.inputNum.text.toString().toInt()
            primeCheck(inputNumber)

        }
        binding.nextApp.setOnClickListener{
            val intent = Intent(this, MainActivity3::class.java)
            startActivity(intent)
        }


    }

    fun primeCheck(inputNumber: Int) {
        var isPrime = true

        var num = 2
        for (i in num..inputNumber - 1) {
            if (inputNumber % num == 0) {
//                "is not prime"
//                Toast.makeText(this, "is not prime", Toast.LENGTH_SHORT).show()
                isPrime = false
            }

            if (isPrime) {
                Toast.makeText(this, "it is prime", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "it is not prime", Toast.LENGTH_SHORT).show()
            }

        }
    }
}