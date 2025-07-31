package com.example.number_print


import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.number_print.databinding.ActivityMain4Binding

class MainActivity4 : AppCompatActivity() {
    private lateinit var binding : ActivityMain4Binding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMain4Binding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.compLength.setOnClickListener {
            val string1 = binding.firststring.text.toString()

            val string2 = binding.secondstring.text.toString()

//            Toast.makeText(this, string1length.compareTo(string2length), Toast.LENGTH_SHORT).show()

            compare(string1,string2)


        }
        binding.next.setOnClickListener{
            val intent = Intent(this, MainActivity5::class.java)
            startActivity(intent)
        }



    }
    private fun compare( string1:  String, string2: String){
//        var result = string1length.compareTo(string2length)
//        Toast.makeText(this, result.toString(), Toast.LENGTH_SHORT).show()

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