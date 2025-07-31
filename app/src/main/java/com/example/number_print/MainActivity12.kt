package com.example.number_print
import WifiLoger
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.Constraints
import androidx.work.Constraints
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.example.number_print.databinding.ActivityMain12Binding
import com.example.number_print.work.WifiLoger


class MainActivity12 : AppCompatActivity() {
    private lateinit var binding: ActivityMain12Binding
    private var workManager = WorkManager.getInstance(this)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMain12Binding.inflate(layoutInflater)
        setContentView(binding.root)


        val constraint = Constraints.Builder().setRequiredNetworkType(NetworkType.UNMETERED).build()
        val request = OneTimeWorkRequestBuilder<WifiLoger>().setConstraints(constraint).build()
        workManager.enqueue(request)

    }
}