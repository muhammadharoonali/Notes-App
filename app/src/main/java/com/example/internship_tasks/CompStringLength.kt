package com.example.internship_tasks


import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.internship_tasks.databinding.ActivityCompStringLengthBinding
import dagger.hilt.android.AndroidEntryPoint
@AndroidEntryPoint
class CompStringLength : AppCompatActivity() {


    private lateinit var binding : ActivityCompStringLengthBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCompStringLengthBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.compLength.setOnClickListener {
            val string1 = binding.firststring.text.toString()

            val string2 = binding.secondstring.text.toString()



            compare(string1,string2)


        }
        binding.next.setOnClickListener{
            val intent = Intent(this, FindSumActivity::class.java)
            startActivity(intent)
        }



    }
    private fun compare( string1:  String, string2: String){

        if (string1.length > string2.length){
            Toast.makeText(this, "first string is greater", Toast.LENGTH_SHORT).show()
        }
        else  if(string1.length == string2.length){
            Toast.makeText(this, "both are equal", Toast.LENGTH_SHORT).show()
        }
        else{
            Toast.makeText(this, "second string is greater", Toast.LENGTH_SHORT).show()
        }

    }
}