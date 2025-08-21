package com.example.internship_tasks.notes_application.view.fragments
import com.example.internship_tasks.notes_application.model.Notes
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.Navigation
import com.example.internship_tasks.notes_application.view_model.NotesAcessViewModel
import com.example.internship_tasks.R
import com.example.internship_tasks.databinding.FragmentNotesAddBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
@AndroidEntryPoint
class NotesAddFragment : Fragment() {
    lateinit var binding : FragmentNotesAddBinding
    private val viewModel: NotesAcessViewModel by viewModels()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentNotesAddBinding.inflate(inflater, container, false)
        // Inflate the layout for this fragment

        binding.addButton.setOnClickListener {
            createNotes(it)
        }
        return binding.root

    }

    override fun onDestroy() {
        super.onDestroy()
    }
    private fun createNotes(it: View) {
       val notesTitle = binding.addTitleNote.text.toString()
        val notesSubtitle = binding.addSubNote.text.toString()
        val notesDesc = binding.addDescNote.text.toString()
        if (notesTitle.isNotBlank() && notesDesc.isNotBlank()) {
            val note = Notes(id = 0,
                title = notesTitle,
                subtitle = notesSubtitle,
                desc = notesDesc
            )

            lifecycleScope.launch {
                viewModel.notesInsert(note)
                Navigation.findNavController(it).navigate(R.id.action_notesAddFragment_to_homeFragment)
                Log.d("NotesAddFragment", "Note added: $note")

            }
        }
    }

}


