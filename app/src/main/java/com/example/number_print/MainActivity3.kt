package com.example.number_print
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.number_print.databinding.ActivityMain3Binding

class MainActivity3 : AppCompatActivity() {
    private lateinit var binding : ActivityMain3Binding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMain3Binding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.checkEven.setOnClickListener{
            val number = binding.num.text.toString().toInt()

            evenCheck(number,)
        }
        binding.next.setOnClickListener{
            val intent = Intent(this, MainActivity4::class.java)
            startActivity(intent)
        }


    }
    fun evenCheck(number: Int) {
        if (number%2==0){
            Toast.makeText(this,number.toString() + "Even", Toast.LENGTH_LONG).show()

        }
        else{
            Toast.makeText(this,number.toString() + "Odd", Toast.LENGTH_LONG).show()

        }
    }

}