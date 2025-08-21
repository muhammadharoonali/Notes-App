package com.example.internship_tasks.notes_application.model
import android.content.Context
import androidx.room.Room
import com.example.internship_tasks.to_do_tasks.interface_data.ToDoTasksDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NotesAppModule {

    @Provides
    @Singleton
    fun provideNotesDb(@ApplicationContext context: Context): NotesDb {
        return Room.databaseBuilder(
            context,
            NotesDb::class.java,
            "NotesApplication"
        ).build()
    }

    @Provides
    fun provideNotesDao(notesDb: NotesDb): NotesDao {
        return notesDb.notesDao()
    }

    @Provides
    fun provideToDoTasksDao(notesDb: NotesDb): ToDoTasksDao {
        return notesDb.toDoTasksDao()
    }
}
