package com.example.internship_tasks.api_app.view_model.paging
import android.util.Log
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.internship_tasks.api_app.model.Photo
import com.example.internship_tasks.api_app.view_model.WallpaperList
class WallpaperPagingSource(
    private val wallpaperApi: WallpaperList
) : PagingSource<Int, Photo>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Photo> {
        val page = params.key ?: 1
        return try {
            val response = wallpaperApi.returnWallpaper(page, 20)
            if (response.isSuccessful) {
                val data = response.body()
                if (data != null) {
                    LoadResult.Page(
                        data = data.photos,
                        prevKey = if (page == 1) null else page - 1,
                        nextKey = if(data.photos.isEmpty()) null else page+1
                    )
                } else {
                    LoadResult.Error(Throwable("Empty response body"))
                }
            } else {
                LoadResult.Error(Throwable("Unsuccessful response: ${response.code()}"))
            }
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Photo>): Int? {
        return state.anchorPosition?.let { position ->
            state.closestPageToPosition(position)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(position)?.nextKey?.minus(1)
        }
    }
}
