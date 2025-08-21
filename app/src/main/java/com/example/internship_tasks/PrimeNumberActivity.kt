package com.example.internship_tasks
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.internship_tasks.databinding.ActivityPrimeCheckBinding


class PrimeNumberActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPrimeCheckBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPrimeCheckBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.isPrime.setOnClickListener {
            val input = binding.inputNum.text
            if (input.isNotEmpty()  ) {
                try {
                    val number = input.toString().toInt()
                    primeCheck(number)

                }
                catch (_: NumberFormatException){
                    Toast.makeText(this, "Enter a valid number", Toast.LENGTH_SHORT).show()
                }

            } else {
                Toast.makeText(this, "Enter a number", Toast.LENGTH_SHORT).show()
            }
        }

        binding.nextApp.setOnClickListener {
            val intent = Intent(this, EvenNumberCheckActivity::class.java)
            startActivity(intent)
        }
    }
    private fun primeCheck(number: Int) {
        if (number < 2) {
            Toast.makeText(this, "It is not prime", Toast.LENGTH_SHORT).show()

        }

        for (i in 2 until number) {
            if (number % i == 0) {
                Toast.makeText(this, "It is not prime", Toast.LENGTH_SHORT).show()

            }
        }

        Toast.makeText(this, "It is prime", Toast.LENGTH_SHORT).show()
    }
}
