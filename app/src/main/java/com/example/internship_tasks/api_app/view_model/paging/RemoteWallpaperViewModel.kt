package com.example.internship_tasks.api_app.view_model.paging
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.internship_tasks.api_app.model.Photo
import com.example.internship_tasks.api_app.view_model.WallpaperList
import kotlinx.coroutines.flow.Flow

class RemoteWallpaperViewModel(wallpaperList: WallpaperList) : ViewModel() {
    val items: Flow<PagingData<Photo>> = Pager(
        config = PagingConfig(
            pageSize = 20,
            enablePlaceholders = false
        ),
        pagingSourceFactory = { WallpaperPagingSource(wallpaperList)}
    ).flow.cachedIn(viewModelScope)
}