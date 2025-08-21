package com.example.internship_tasks.data_store.view.model.view
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.lifecycle.lifecycleScope
import com.example.internship_tasks.databinding.ActivityLightModeDarkModeBinding
import com.example.internship_tasks.wifi_logger.WifiLogsActivity
import kotlinx.coroutines.launch

class LightModeDarkModeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLightModeDarkModeBinding
    private  val  saveUserPreferences = SaveUserPreferences()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLightModeDarkModeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.appNext.setOnClickListener {
            val intent = Intent(this, WifiLogsActivity::class.java)
            startActivity(intent)
        }

        lifecycleScope.launch {
            saveUserPreferences.getPreferences(this@LightModeDarkModeActivity).collect {
                val mode = if (it) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
                AppCompatDelegate.setDefaultNightMode(mode)
                binding.switchToggle.isChecked = it
            }
        }

        binding.switchToggle.setOnCheckedChangeListener { _, isChecked ->
            lifecycleScope.launch {
               saveUserPreferences.saveUserPrefs(this@LightModeDarkModeActivity, isChecked)
            }
        }
    }
}