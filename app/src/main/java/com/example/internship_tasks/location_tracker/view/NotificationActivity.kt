package com.example.internship_tasks.location_tracker.view
import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.example.internship_tasks.LoginScreenActivity
import com.example.internship_tasks.databinding.ActivityNotificationBinding
import com.example.internship_tasks.exam_app.view.WrittenExamActivity
import com.example.internship_tasks.location_tracker.view.foreground_service.ForegroundService
import com.example.internship_tasks.to_do_tasks.view.ToDoTaskActivity

class NotificationActivity : AppCompatActivity() {
    private lateinit var binding: ActivityNotificationBinding
    private val LOCATION_PERMISSION_REQUEST_CODE = 908

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNotificationBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.openNext.setOnClickListener {
            val intent = Intent(this, WrittenExamActivity::class.java)
            startActivity(intent)
        }

        if (ContextCompat.checkSelfPermission(
                this, Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            startLocationService()
        } else {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                LOCATION_PERMISSION_REQUEST_CODE
            )
        }
    }

    private fun startLocationService() {
        ContextCompat.startForegroundService(
            this, Intent(this, ForegroundService::class.java)
        )
    }

    override fun onRequestPermissionsResult(
        requestCode: Int, permissions: Array<out String>, grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE &&
            grantResults.isNotEmpty() &&
            grantResults[0] == PackageManager.PERMISSION_GRANTED
        ) {
            startLocationService()
        }
    }
}
