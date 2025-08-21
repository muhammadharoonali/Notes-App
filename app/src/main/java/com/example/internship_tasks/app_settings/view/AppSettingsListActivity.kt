package com.example.internship_tasks.app_settings.view
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.internship_tasks.app_settings.adapter.AppSettingsAdapter
import com.example.internship_tasks.app_settings.model.AppSettings
import com.example.internship_tasks.databinding.ActivityAppSettingsListBinding

class AppSettingsListActivity : AppCompatActivity() {
    private lateinit var binding : ActivityAppSettingsListBinding
    private lateinit var adapter: AppSettingsAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAppSettingsListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val appLaunc = arrayListOf(
            AppSettings("Camera"),
            AppSettings("Dark Mode"),
            AppSettings("Airbnb"),
            AppSettings("Listen the music"),
            AppSettings("Maps"),
            AppSettings("Notes"),
            AppSettings("Wi-Fi"),
            AppSettings("OneDerive"),
            AppSettings("Aliexpress"),
            AppSettings("Gallery"),
            AppSettings("Bluetooth"),
            AppSettings("Mobile Data"))
        adapter = AppSettingsAdapter(appLaunc)
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter


    }
}