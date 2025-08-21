package com.example.internship_tasks.to_do_tasks.adapter
import android.app.Activity
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.internship_tasks.databinding.TasksListBinding
import com.example.internship_tasks.to_do_tasks.model.ToDoTasksData

class TasksAdapter( var context : Activity, val onDeleteTask: (ToDoTasksData)-> Unit) : RecyclerView.Adapter<TasksAdapter.TasksViewHolder>(){
    private var todoTasksList: List<ToDoTasksData> = emptyList()
    class TasksViewHolder(val binding: TasksListBinding
    ): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TasksViewHolder {
val binding = TasksListBinding.inflate(LayoutInflater.from(parent.context), parent, false
)
        return TasksViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TasksAdapter.TasksViewHolder, position: Int) {
        val currentItem = todoTasksList[position]
        val title = currentItem.taskName
        val isComp = currentItem.taskImp
        holder.binding.taskName.text = title
        holder.binding.iscompleted.text = isComp
        holder.binding.onDel.setOnClickListener {
            onDeleteTask(currentItem)
        }

    }

    override fun getItemCount(): Int {
       return todoTasksList.size
    }
    fun setTasks(newList: List<ToDoTasksData>){
        this.todoTasksList = newList
        notifyDataSetChanged()
    }

}