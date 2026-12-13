package com.prpl7.island

import android.app.Service
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.drawable.GradientDrawable
import android.os.Build
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.view.WindowManager.LayoutParams
import android.widget.TextView
import android.content.Context
import android.content.pm.ServiceInfo

class IslandService : Service() {

    private lateinit var windowManager: WindowManager
    private var islandView: TextView? = null

    override fun onCreate() {
        super.onCreate()

        createNotification()
        windowManager = getSystemService(Context.WINDOW_SERVICE) as WindowManager

        val background = GradientDrawable().apply {
            setColor(Color.BLACK)
            cornerRadius = 60f
            setStroke(3, Color.rgb(180, 80, 255))
        }

        islandView = TextView(this).apply {
            text = "PRPL7  ✦  ●"
            textSize = 15f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(35, 18, 35, 18)
            this.background = background
        }

        val params = LayoutParams(
            LayoutParams.WRAP_CONTENT,
            LayoutParams.WRAP_CONTENT,
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
                LayoutParams.TYPE_APPLICATION_OVERLAY
            else
                LayoutParams.TYPE_PHONE,
            LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.CENTER_HORIZONTAL
            y = 35
        }

        windowManager.addView(islandView, params)
    }

    private fun createNotification() {
        val channelId = "prpl7_channel"

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "PRPL7 Island",
                NotificationManager.IMPORTANCE_LOW
            )
            getSystemService(NotificationManager::class.java)
                .createNotificationChannel(channel)
        }

        val notification = Notification.Builder(this, channelId)
            .setContentTitle("PRPL7 is running")
            .setContentText("Your island is active")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .build()

        if (Build.VERSION.SDK_INT >= 34) {
            startForeground(
                1,
                notification,
                ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE
            )
        } else {
            startForeground(1, notification)
        }
    }

    override fun onDestroy() {
        islandView?.let {
            windowManager.removeView(it)
        }
        islandView = null
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
