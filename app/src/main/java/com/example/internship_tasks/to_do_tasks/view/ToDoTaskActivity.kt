package com.example.internship_tasks.to_do_tasks.view
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.internship_tasks.databinding.ActivityToDoTaskBinding
import com.example.internship_tasks.to_do_tasks.adapter.TasksAdapter
import com.example.internship_tasks.to_do_tasks.view_model.ToDoTasksViewModel
import kotlinx.coroutines.launch


class ToDoTaskActivity : AppCompatActivity() {
    private lateinit var binding: ActivityToDoTaskBinding
    private val viewModel: ToDoTasksViewModel by viewModels()
    private lateinit var adapter: TasksAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityToDoTaskBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = TasksAdapter(this) { task ->
            lifecycleScope.launch {
                viewModel.deleteToDo(task)
            }
       }

        binding.tasksRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.tasksRecyclerView.adapter = adapter

        // Start collecting tasks
        lifecycleScope.launch {
            viewModel.getTodo().collect { taskList ->
                adapter.setTasks(taskList)
                Log.d("adapter tasks", "${adapter.setTasks(taskList)}")
                Log.d("ToDoTaskActivity", "Received tasks: ${taskList.size}")
            }
        }

        // Add button click
        binding.addBtn.setOnClickListener {
            val intent = Intent(this, AddTodoActivity::class.java)
            startActivity(intent)
        }
    }
}
