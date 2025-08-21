package com.example.internship_tasks.ui_design
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.internship_tasks.databinding.ProfileLayoutDesignBinding

class ProfileDesignActivity : AppCompatActivity() {
    private lateinit var binding  : ProfileLayoutDesignBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ProfileLayoutDesignBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}