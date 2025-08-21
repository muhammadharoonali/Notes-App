package com.example.internship_tasks
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.internship_tasks.databinding.ActivityFindRectangleBinding
import com.example.internship_tasks.work.order.OrderFormActivity

class FindRectangleActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFindRectangleBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFindRectangleBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.rectangles.setOnClickListener{
            val lengthId = binding.length.text.toString()
            val heightId = binding.height.text.toString()


            if(lengthId.isNotEmpty() || heightId.isNotEmpty()){
                try {
                   val length = lengthId.toInt()
                    val height = heightId.toInt()
                    rectangleResult(length, height)

                }
                catch (_: NumberFormatException){
                    Toast.makeText(this, "Enter a valid number", Toast.LENGTH_SHORT).show()

                }
            }
            else{
                Toast.makeText(this, "Enter a number", Toast.LENGTH_SHORT).show()
            }


        }
        binding.nextbutton.setOnClickListener {
            val intent = Intent(this, OrderFormActivity::class.java)
            startActivity(intent)
        }

    }
    fun rectangleResult(lengthId: Int, heightId: Int) {
        val rectangleResult  = lengthId*heightId
        Toast.makeText(this, rectangleResult.toString(), Toast.LENGTH_SHORT).show()

    }

}
