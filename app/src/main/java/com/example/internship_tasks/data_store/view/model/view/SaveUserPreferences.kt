package com.example.internship_tasks.data_store.view.model.view
import android.content.Context
import com.example.internship_tasks.data_store.view.model.model.userPreferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map


class SaveUserPreferences {
    suspend fun saveUserPrefs(context: Context, isDarkMode: Boolean) {
        context.userPreferencesDataStore.updateData { currentPrefs ->
            currentPrefs.toBuilder().setIsDarkMode(isDarkMode).build()

        }

    }
    fun getPreferences(context: Context): Flow<Boolean> {
        return context.userPreferencesDataStore.data.map {
            it.isDarkMode
        }
    }

}