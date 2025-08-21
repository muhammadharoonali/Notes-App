package com.example.internship_tasks.work.order


import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.internship_tasks.data_store.view.model.view.LightModeDarkModeActivity
//import com.example.number_print.databinding.ActivityMain10Binding
import com.example.internship_tasks.databinding.ActivityOrderFormBinding


class OrderFormActivity : AppCompatActivity() {
    companion object{
        const val KEY = "com.example.number_print.work.order.OrderFormActivity.KEY"
    }
    private lateinit var binding: ActivityOrderFormBinding
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        binding = ActivityOrderFormBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.order.setOnClickListener {
            val  orderList = binding.name.text.toString()+  " "  + binding.des.text.toString()+" "+
                    binding.price.text.toString()
            intent = Intent(this, OrderInfoActivity::class.java)
                .putExtra(KEY,orderList)
            startActivity(intent)

        }
        binding.nextApp.setOnClickListener {
            val intent = Intent(this, LightModeDarkModeActivity::class.java)
            startActivity(intent)
        }


        }

    }
