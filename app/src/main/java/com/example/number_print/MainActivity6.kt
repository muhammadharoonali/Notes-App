package com.example.number_print
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.number_print.databinding.ActivityMain6Binding

class MainActivity6 : AppCompatActivity() {
    private var attempt = 0
    private var maxAttempt = 3
    private val guessRight = "59"
    private lateinit var binding : ActivityMain6Binding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMain6Binding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.guessButton.setOnClickListener{

            val guessText = binding.guess.text.toString()
            guessAttempt(guessText)

        }
        binding.nextApp.setOnClickListener{
            val intent = Intent(this, MainActivity7::class.java)
            startActivity(intent)
        }




    }
    fun guessAttempt(guessText: String){
        if(guessText == guessRight){
            Toast.makeText(this, "You win", Toast.LENGTH_SHORT).show()
        }
        else {
            attempt++
            if (attempt <= maxAttempt){
                Toast.makeText(this, "you have another chance", Toast.LENGTH_SHORT).show()
            }
            else{
                Toast.makeText(this, "you are failed", Toast.LENGTH_SHORT).show()
            }

        }
    }
}
