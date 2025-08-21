package com.example.internship_tasks
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.internship_tasks.databinding.ActivityGuessGameBinding


class GuessGameActivity : AppCompatActivity() {
    private var attempt = 0
    private val maxAttempt = 3
    private val guessRight = "59"
    private lateinit var binding: ActivityGuessGameBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGuessGameBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.guessButton.setOnClickListener {
            val guessText = binding.guess.text.toString()
            guessAttempt(guessText)
        }

        binding.nextApp.setOnClickListener {
            val intent = Intent(this, StringLengthCheck::class.java)
            startActivity(intent)
        }
        }
         fun guessAttempt(guessText: String) {
            if (guessText == guessRight) {
                Toast.makeText(this, "congratulations for winning the game", Toast.LENGTH_SHORT).show()

            } else {
                attempt++
                if (attempt < maxAttempt) {
                    Toast.makeText(this, "You have another chance", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "You are failed", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
