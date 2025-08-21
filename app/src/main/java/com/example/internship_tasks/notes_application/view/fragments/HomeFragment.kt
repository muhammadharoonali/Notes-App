package com.example.internship_tasks.notes_application.view.fragments
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.example.internship_tasks.notes_application.model.Notes
import com.example.internship_tasks.notes_application.view.adapter.NotesRecAdapter
import com.example.internship_tasks.notes_application.view_model.NotesAcessViewModel
import com.example.internship_tasks.R
import com.example.internship_tasks.databinding.FragmentHomeBinding
import com.example.internship_tasks.location_tracker.view.NotificationActivity
import com.example.internship_tasks.to_do_tasks.view.ToDoTaskActivity
import dagger.hilt.android.AndroidEntryPoint

import kotlinx.coroutines.launch

@AndroidEntryPoint
class HomeFragment : Fragment() {
    private lateinit var binding: FragmentHomeBinding
    private lateinit var listOfNotes: ArrayList<Notes>
    private lateinit var noteAdapter: NotesRecAdapter
    private val notesViewModel: NotesAcessViewModel by viewModels()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
binding.openNext.setOnClickListener {
    val intent = Intent(requireContext(), NotificationActivity::class.java)
   startActivity(intent)

}
        // Floating action button click
        binding.floatingActionButton.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_notesAddFragment)
        }
        listOfNotes = arrayListOf()
        //  Initialize adapter once
        noteAdapter = NotesRecAdapter(listOfNotes, this) { note ->
            // Delete from Room DB
            lifecycleScope.launch {
                notesViewModel.deleteNotes(note)
                // Remove from local list
                listOfNotes.remove(note)
                noteAdapter.notifyDataSetChanged()
            }
        }

        binding.recyclerViews.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.recyclerViews.adapter = noteAdapter

        // Observe LiveData
        lifecycleScope.launch{
         notesViewModel.getAllData().observe(viewLifecycleOwner, Observer { data ->
            data?.let {
                listOfNotes.clear()
                listOfNotes.addAll(it)
                noteAdapter.notifyDataSetChanged()

            }
        })}

        return binding.root
    }
}


