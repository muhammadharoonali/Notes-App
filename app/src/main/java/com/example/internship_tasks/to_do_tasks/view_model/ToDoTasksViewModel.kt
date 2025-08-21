package com.example.internship_tasks.to_do_tasks.view_model
import androidx.lifecycle.ViewModel
import com.example.internship_tasks.to_do_tasks.model.ToDoTasksData
import com.example.internship_tasks.to_do_tasks.model.ToDoTasksRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
class ToDoTasksViewModel @Inject constructor(private val toDoTasksRepo: ToDoTasksRepo): ViewModel(){
    suspend fun insertTodo(toDoTasksData: ToDoTasksData){
        return toDoTasksRepo.insertTodo(toDoTasksData)
    }
    fun getTodo(): Flow<List<ToDoTasksData>>{
        return toDoTasksRepo.getToDo()
    }
    suspend fun deleteToDo(toDoTasksData: ToDoTasksData){
        return toDoTasksRepo.deleteTodo(toDoTasksData)

    }
}