package com.example.number_print
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.number_print.databinding.ActivityMain11Binding

class MainActivity11 : AppCompatActivity() {
    private lateinit var  binding : ActivityMain11Binding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    binding = ActivityMain11Binding.inflate(layoutInflater)
        setContentView(binding.root)
      val orderOfCustomer =  intent.getStringExtra(MainActivity10.KEY)
        binding.diplayList.text = "You placed order for $orderOfCustomer"

    }
}