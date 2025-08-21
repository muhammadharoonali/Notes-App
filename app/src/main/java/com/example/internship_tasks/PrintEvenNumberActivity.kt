package com.example.internship_tasks
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.internship_tasks.databinding.ActivityPrintEvenNumberBinding
class PrintEvenNumberActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPrintEvenNumberBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPrintEvenNumberBinding.inflate(layoutInflater)
        setContentView(binding.root)
        printEvenNumber()
        binding.nextApp.setOnClickListener{
            val intent = Intent(this, PrimeNumberActivity::class.java)
            startActivity(intent)
        }
    }
    var resultEvenNumber = ""
    fun printEvenNumber() {
        for (i in 10 downTo 1) {
            if (i % 2 == 0) {
                resultEvenNumber += "$i\n"

            }
        }
        binding.printNumber.text = resultEvenNumber
    }
}