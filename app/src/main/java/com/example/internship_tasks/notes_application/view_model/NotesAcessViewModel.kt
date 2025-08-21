package com.example.internship_tasks.notes_application.view_model
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.internship_tasks.notes_application.model.Notes
import com.example.internship_tasks.notes_application.model.NotesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
@HiltViewModel
class NotesAcessViewModel @Inject constructor(private val repository: NotesRepository): ViewModel() {
    suspend fun getAllData(): LiveData<List<Notes>> {
        return repository.getAllNotes()
    }
    suspend fun notesInsert(notes: Notes) {
      return repository.insertNotes(notes)

    }
    suspend fun deleteNotes(notes: Notes) {
      return repository.deleteNotes(notes)


    }
    suspend fun updateNotes(notes: Notes) {

            repository.updatedNotes(notes)

    }
}
