package com.example.internship_tasks.api_app.view

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.internship_tasks.FindSumActivity
import com.example.internship_tasks.api_app.adapter.WallpaperAdapter
import com.example.internship_tasks.api_app.view_model.RetroInstance
import com.example.internship_tasks.api_app.view_model.WallpaperList
import com.example.internship_tasks.api_app.view_model.paging.RemoteWallpaperViewModel
import com.example.internship_tasks.api_app.view_model.paging.RemoteWallpaperVmFactory
import com.example.internship_tasks.databinding.ActivityApiScreenBinding
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ApiScreenActivity : AppCompatActivity() {

    private  lateinit var remoteWallpaperViewModel: RemoteWallpaperViewModel
    private lateinit var wallpaperAdapter: WallpaperAdapter
    private lateinit var binding: ActivityApiScreenBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityApiScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.openNextScreen.setOnClickListener {
            val intent = Intent(this, FindSumActivity::class.java)
            startActivity(intent)
        }
        val retrofit = RetroInstance.retroBuilder().create(WallpaperList::class.java)
        val factory = RemoteWallpaperVmFactory(retrofit)

        remoteWallpaperViewModel = ViewModelProvider(this, factory)[RemoteWallpaperViewModel::class.java]

        setupRecyclerView()
        observeData()
    }

    private fun setupRecyclerView() {
        wallpaperAdapter = WallpaperAdapter()
        binding.recyclerView.layoutManager = GridLayoutManager(this, 2)
        binding.recyclerView.adapter = wallpaperAdapter
    }

    private fun observeData() {
        lifecycleScope.launch {
            remoteWallpaperViewModel.items.collectLatest {

                wallpaperAdapter.submitData(it)
            }
        }
    }
}
