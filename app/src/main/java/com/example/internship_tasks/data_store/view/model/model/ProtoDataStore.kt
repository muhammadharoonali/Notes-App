package com.example.internship_tasks.data_store.view.model.model

import androidx.datastore.core.DataStore
import android.content.Context
import androidx.datastore.dataStore
import com.example.internship_tasks.data_store.view.UserPreferences
import com.example.internship_tasks.data_store.view.model.view_model.UserPreferencesSerializer
val Context.userPreferencesDataStore: DataStore<UserPreferences> by dataStore(
    fileName = "user_prefs.pb",
    serializer = UserPreferencesSerializer
)
