package com.example.internship_tasks.notes_application.model

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
//import com.example.number_print.NotesApp.dbModel.DbEntities
@Dao
interface NotesDao {
    @Query("SELECT * FROM Notes")
    fun getAll(): LiveData<List<Notes>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertNotes(notes: Notes)

    @Delete
 suspend fun deleteNoteById(notes: Notes)
    @Update
    suspend fun updateNotes(notes: Notes)
}

