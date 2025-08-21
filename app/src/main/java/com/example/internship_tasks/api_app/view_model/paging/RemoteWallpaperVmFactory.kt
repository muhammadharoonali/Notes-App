package com.example.internship_tasks.api_app.view_model.paging
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.internship_tasks.api_app.view_model.WallpaperList

class RemoteWallpaperVmFactory(private val wallpaperList: WallpaperList) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return RemoteWallpaperViewModel(wallpaperList) as T
    }
}