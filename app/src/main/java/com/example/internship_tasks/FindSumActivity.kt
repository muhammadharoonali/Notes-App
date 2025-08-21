package com.example.internship_tasks
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.internship_tasks.databinding.ActivityFindSumBinding



import kotlin.jvm.java

class FindSumActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFindSumBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFindSumBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.next.setOnClickListener {
            intent = Intent(this, GuessGameActivity::class.java)
            startActivity(intent)
        }

        binding.sum.setOnClickListener {
            val firstNum = binding.fistNumber.text.toString()
            val secondNum = binding.secondNumber.text.toString()

            if (firstNum.toString().isNotEmpty() || secondNum.toString().isNotEmpty()) {
                val sumResult = firstNum.toInt() + secondNum.toInt()
                Toast.makeText(this, sumResult.toString(), Toast.LENGTH_SHORT).show()
            }
            else {
                Toast.makeText(this, "Enter a number", Toast.LENGTH_SHORT).show()
            }


        }
    }
}



