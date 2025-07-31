package com.example.number_print


import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.number_print.databinding.ActivityMain10Binding

class MainActivity10 : AppCompatActivity() {
    companion object{
        const val KEY = "com.example.number_print.MainActivity10.KEY"
    }
    private lateinit var binding: ActivityMain10Binding
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        binding = ActivityMain10Binding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.order.setOnClickListener {
            val  orderList = binding.name.text.toString()+  " "  + binding.des.text.toString()+" "+
                    binding.price.text.toString()
            intent = Intent(this, MainActivity11::class.java)
                .putExtra(KEY,orderList)
            startActivity(intent)

        }
        binding.nextApp.setOnClickListener {
            val intent = Intent(this, MainActivity10::class.java)
            startActivity(intent)
        }


        }

    }
