package com.example.number_print
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.number_print.databinding.ActivityMain5Binding
import kotlin.jvm.java

class MainActivity5 : AppCompatActivity() {
    private lateinit var binding: ActivityMain5Binding
    //    val secondNumber get() = secondNumber
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMain5Binding.inflate(layoutInflater)

        setContentView(binding.root)
//    val  firstNum = findViewById<EditText>(R.id.fistNumber)
//    val  secondNum = findViewById<EditText>(R.id.secondNumber)
//    var sum =  findViewById<Button>(R.id.Sum)
        binding.sum.setOnClickListener{
            val firstNum = binding.fistNumber?.text.toString().toInt()
            val secondNum = binding.secondNumber?.text.toString().toInt()
            var sumResult = firstNum+secondNum


            Toast.makeText(this,sumResult.toString(), Toast.LENGTH_SHORT).show()
        }
        binding.next.setOnClickListener {
            intent = Intent(this, MainActivity6::class.java)
            startActivity(intent)
        }

    }




}
