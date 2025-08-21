package com.example.internship_tasks

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.internship_tasks.databinding.ActivityDiceRollerBinding
//import com.example.number_print.databinding.ActivityDiceRollerBinding
//import com.example.internship_tasks.databinding.ActivityDiceRollerBinding
import kotlin.random.Random

class DiceRollerGameActivity : AppCompatActivity() {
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


