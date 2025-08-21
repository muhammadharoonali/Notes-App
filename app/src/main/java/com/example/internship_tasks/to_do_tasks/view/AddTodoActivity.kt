package com.example.internship_tasks.to_do_tasks.view
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.internship_tasks.databinding.ActivityAddTodoBinding
import com.example.internship_tasks.to_do_tasks.model.ToDoTasksData
import com.example.internship_tasks.to_do_tasks.view_model.ToDoTasksViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
@AndroidEntryPoint
class AddTodoActivity : AppCompatActivity() {
    private lateinit var binding : ActivityAddTodoBinding
    private val viewModel : ToDoTasksViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddTodoBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.btnAdd.setOnClickListener {
            createTask(it)
                    }
    }
    private fun createTask(it: View) {
        val titleTask = binding.taskTitle.text.toString()
        val isComp = binding.isComp.text.toString()
        if (titleTask.isNotBlank() && isComp.isNotBlank()){
        val toDoTasksData = ToDoTasksData(0,
            taskName = titleTask,
            taskImp = isComp)
            lifecycleScope.launch {
                viewModel.insertTodo(toDoTasksData)

            }
            val intent = Intent(this, ToDoTaskActivity::class.java)
            startActivity(intent)
            finish()

    }
    else
    {
        Toast.makeText(this, "Please fill the both fields", Toast.LENGTH_SHORT).show()
    }
    }
}