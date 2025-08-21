package com.example.internship_tasks.notes_application.view.adapter
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.internship_tasks.notes_application.model.Notes
import com.example.internship_tasks.notes_application.view.fragments.HomeFragment
import com.example.internship_tasks.databinding.CardItemsBinding
class NotesRecAdapter(var notesList: ArrayList<Notes>, var context: HomeFragment,
                      val onDeleteClick: (Notes) -> Unit ):
RecyclerView.Adapter<NotesRecAdapter.MyViewHolder>(){
    class MyViewHolder(val binding: CardItemsBinding): RecyclerView.ViewHolder
        (binding.root) {

    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyViewHolder {
        val binding = CardItemsBinding.inflate(LayoutInflater.from(parent.context),parent, false)
        return MyViewHolder(binding)

    }
    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val currentItem = notesList[position]
        val noteTitle = currentItem.title
        val noteDesc = currentItem.desc
        val noteSubtitle = currentItem.subtitle
        holder.binding.titleNotes.text = noteTitle.toString()
        holder.binding.subtitleNotes.text = noteSubtitle.toString()
        holder.binding.descriptionNotes.text = noteDesc.toString()
        holder.binding.deleteBtn.setOnClickListener {
            onDeleteClick(currentItem)
        }
    }
    override fun getItemCount(): Int {
        return notesList.size
    }
}