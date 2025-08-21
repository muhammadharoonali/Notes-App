package com.example.internship_tasks
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.internship_tasks.api_app.view.ApiScreenActivity
import com.example.internship_tasks.databinding.ActivityEvenCheckBinding



class EvenNumberCheckActivity : AppCompatActivity() {
    private lateinit var binding : ActivityEvenCheckBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEvenCheckBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.checkEven.setOnClickListener{
            val number = binding.num.text.toString()
            if(number.isNotEmpty()){
                try {
                    val numbers = number.toInt()
                    evenNumberCheck(numbers)
                }
                catch (_: NumberFormatException){
                    Toast.makeText(this, "Enter a valid number", Toast.LENGTH_SHORT).show()

                }
            }
            else{
                Toast.makeText(this, "Enter a number", Toast.LENGTH_SHORT).show()
            }
        }
        binding.next.setOnClickListener{
            val intent = Intent(this, ApiScreenActivity::class.java)
            startActivity(intent)
        }


    }
    fun evenNumberCheck(number: Int) {
        if (number%2==0){
            Toast.makeText(this,number.toString() + "Even", Toast.LENGTH_SHORT).show()

        }
        else{
            Toast.makeText(this,number.toString() + "Odd", Toast.LENGTH_SHORT).show()

        }
    }

}