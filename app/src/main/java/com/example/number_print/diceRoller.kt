package com.example.number_print

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.number_print.databinding.ActivityDiceRollerBinding
import kotlin.random.Random

class diceRoller : AppCompatActivity() {
    private lateinit var binding: ActivityDiceRollerBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDiceRollerBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.dice.setOnClickListener {
            diceRolling()
        }
    }
        private fun diceRolling() {
            val roll = Random.nextInt(6)+1
            binding.diceRolled.text = roll.toInt().toString()

    }
}


