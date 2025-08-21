package com.example.internship_tasks.work.order
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.internship_tasks.databinding.ActivityOrderInfoBinding

class OrderInfoActivity : AppCompatActivity() {
    private lateinit var  binding : ActivityOrderInfoBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    binding = ActivityOrderInfoBinding.inflate(layoutInflater)
        setContentView(binding.root)
      val orderOfCustomer =  intent.getStringExtra(OrderFormActivity.KEY)
        binding.diplayList.text = "You placed order for $orderOfCustomer"

    }
}