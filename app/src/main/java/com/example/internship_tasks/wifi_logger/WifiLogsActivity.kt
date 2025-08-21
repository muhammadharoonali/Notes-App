package com.example.internship_tasks.wifi_logger
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.Constraints
import com.example.internship_tasks.notes_application.view.activities.NotesViewActivity
import com.example.internship_tasks.databinding.ActivityWifiLogsBinding
class WifiLogsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityWifiLogsBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWifiLogsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.goNext.setOnClickListener {
            val intent = Intent(this, NotesViewActivity::class.java)
            startActivity(intent)
        }
        val workManager = WorkManager.getInstance(this)
//        val constraint = Constraints.Builder().
//        setRequiredNetworkType(NetworkType.UNMETERED).build()
        val request = OneTimeWorkRequestBuilder<WifiLoger>().build()
        workManager.enqueue(request)


    }
}