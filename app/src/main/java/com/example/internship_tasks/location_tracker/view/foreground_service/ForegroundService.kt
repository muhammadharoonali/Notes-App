package com.example.internship_tasks.location_tracker.view.foreground_service
import android.Manifest
import android.app.*
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.os.Build
import android.os.IBinder
import android.os.Looper
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import com.example.internship_tasks.R
import com.example.internship_tasks.location_tracker.view.NotificationActivity
import com.google.android.gms.location.*
class ForegroundService : Service() {

    private val channelId = "01"
    private val channelName = "Location Tracker Application"
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var locationCallback: LocationCallback
    private lateinit var notificationManager: NotificationManager
    override fun onBind(intent: Intent?): IBinder? {
        return null
    }
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d("location Service", "it is being fetched")
        createNotificationChannel()


        startForeground(1, getNotification("location  is being fetched"))



            startLocationUpdates()




        return START_NOT_STICKY
    }
    private fun createNotificationChannel() {
        notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            Log.d("Notification", "Notification is working")
            val channel = NotificationChannel(
                channelId,
                channelName,
                NotificationManager.IMPORTANCE_HIGH
            )
            notificationManager.createNotificationChannel(channel)
        }
    }

    private fun getNotification(locationText: String): Notification {
        val notificationIntent = Intent(this, NotificationActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(
            this, 0, notificationIntent,
            PendingIntent.FLAG_IMMUTABLE
        )
        Log.d("getNotification", "Getting the notification")

        return NotificationCompat.Builder(this, channelId)
            .setContentTitle("Location Tracking App")
            .setContentText(locationText)
            .setSmallIcon(R.drawable.noteslogo)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(pendingIntent)
            .build()
    }

    private fun startLocationUpdates() {
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        val locationRequest = LocationRequest.Builder(
            Priority.PRIORITY_HIGH_ACCURACY,
            900000


        ).build()
        Log.d("Location  request", "Getting the location updated every 15 minutes")
        locationCallback = object : LocationCallback() {
            override fun onLocationResult(locationResult: LocationResult) {
                for (location: Location in locationResult.locations) {
                    val lat = location.latitude
                    val lon = location.longitude
                    Log.d("LocationUpdate", "Location: $lat, $lon")
                    Log.d("Location lat and long", "this is logcat")
                    val locationText = "Lat: $lat, Lon: $lon"
                    // Update the notification with location
                    val updatedNotification = getNotification(locationText)
                    notificationManager.notify(1, updatedNotification)
                }
            }
        }
        if (
            ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) ==
            PackageManager.PERMISSION_GRANTED
        ) {
            fusedLocationClient.requestLocationUpdates(
                locationRequest,
                locationCallback,
                Looper.getMainLooper()
            )
        }
        else {
            Log.w("Permission", "Location permission not granted")
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        fusedLocationClient.removeLocationUpdates(locationCallback)
    }
}
