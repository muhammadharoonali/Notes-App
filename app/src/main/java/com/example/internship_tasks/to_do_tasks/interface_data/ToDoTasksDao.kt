package com.example.internship_tasks.to_do_tasks.interface_data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.internship_tasks.to_do_tasks.model.ToDoTasksData
import kotlinx.coroutines.flow.Flow

@Dao
interface ToDoTasksDao {
    @Insert
    suspend fun insertTodo(toDoTasksData: ToDoTasksData)
    @Query("SELECT * FROM ToDoTasksData")
    fun getToDo(): Flow<List<ToDoTasksData>>
    @Delete
    suspend fun deleteTodo(toDoTasksData: ToDoTasksData)
}