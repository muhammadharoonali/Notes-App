package com.example.internship_tasks.to_do_tasks.model
import com.example.internship_tasks.notes_application.model.NotesDb
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ToDoTasksRepo @Inject constructor(private val todoTasksDb: NotesDb) {
    suspend fun insertTodo(toDoTasksData: ToDoTasksData){
        return todoTasksDb.toDoTasksDao().insertTodo(toDoTasksData)
    }
   fun getToDo(): Flow<List<ToDoTasksData>>{
        return todoTasksDb.toDoTasksDao().getToDo()
    }
    suspend fun deleteTodo(toDoTasksData: ToDoTasksData){
        return todoTasksDb.toDoTasksDao().deleteTodo(toDoTasksData)
    }
}