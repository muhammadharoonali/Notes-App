package com.example.internship_tasks.notes_application.view.activities
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.internship_tasks.databinding.ActivityNotesViewBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class NotesViewActivity : AppCompatActivity() {
    private lateinit var binding: ActivityNotesViewBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
     binding = ActivityNotesViewBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}