package com.example.internship_tasks.notes_application.model
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "Notes")
data class Notes(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val title: String?,
    val desc: String?,
    val subtitle: String?
) {

}