package com.example.internship_tasks.notes_application.model


import androidx.room.Database

import androidx.room.RoomDatabase
import com.example.internship_tasks.to_do_tasks.interface_data.ToDoTasksDao
import com.example.internship_tasks.to_do_tasks.model.ToDoTasksData

@Database(entities = [Notes::class, ToDoTasksData::class], version = 1)
abstract class NotesDb : RoomDatabase() {
    abstract fun notesDao(): NotesDao
    abstract fun toDoTasksDao(): ToDoTasksDao

        }


