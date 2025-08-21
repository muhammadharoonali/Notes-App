package com.example.internship_tasks.notes_application.model

import androidx.lifecycle.LiveData
import javax.inject.Inject


    class NotesRepository @Inject constructor(private val notesDb: NotesDb) {
     fun getAllNotes() : LiveData<List<Notes>> {
        return notesDb.notesDao().getAll()
     }
    suspend fun insertNotes(notes: Notes){
        return notesDb.notesDao().insertNotes(notes)
    }
    suspend fun deleteNotes(notes: Notes){
        return notesDb.notesDao().deleteNoteById(notes)

    }
    suspend fun updatedNotes(notes: Notes){
        return notesDb.notesDao().updateNotes(notes)
    }

}