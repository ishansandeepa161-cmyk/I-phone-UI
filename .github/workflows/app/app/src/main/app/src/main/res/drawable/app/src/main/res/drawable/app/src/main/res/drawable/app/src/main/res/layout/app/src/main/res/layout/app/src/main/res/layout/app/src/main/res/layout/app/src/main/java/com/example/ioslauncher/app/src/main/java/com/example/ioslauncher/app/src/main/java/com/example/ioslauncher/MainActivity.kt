package com.example.ioslauncher

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.GridView
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvNotifications: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvNotifications = findViewById(R.id.tv_notifications)
        val appGrid: GridView = findViewById(R.id.app_grid)
        val dockBar: LinearLayout = findViewById(R.id.dock_bar)

        val pm = packageManager
        val intent = Intent(Intent.ACTION_MAIN, null).apply {
            addCategory(Intent.CATEGORY_LAUNCHER)
        }

        val apps = pm.queryIntentActivities(intent, 0)
            .map { resolve ->
                AppItem(
                    name = resolve.loadLabel(pm).toString(),
                    packageName = resolve.activityInfo.packageName,
                    icon = resolve.loadIcon(pm)
                )
            }
            .sortedBy { it.name.lowercase() }

        appGrid.adapter = AppAdapter(apps) { item -> launchApp(item.packageName) }

        apps.take(4).forEach { dockApp ->
            val iconView = ImageView(this).apply {
                val size = (48 * resources.displayMetrics.density).toInt()
                val margin = (10 * resources.displayMetrics.density).toInt()
                layoutParams = LinearLayout.LayoutParams(size, size).apply {
                    setMargins(margin, 0, margin, 0)
                }
                setImageDrawable(dockApp.icon)
                setOnClickListener { launchApp(dockApp.packageName) }
            }
            dockBar.addView(iconView)
        }

        findViewById<Button>(R.id.btn_wifi).setOnClickListener {
            startActivity(Intent(Settings.ACTION_WIFI_SETTINGS))
        }

        findViewById<Button>(R.id.btn_lock_preview).setOnClickListener {
            startActivity(Intent(this, LockScreenActivity::class.java))
        }

        findViewById<Button>(R.id.btn_notif_perm).setOnClickListener {
            startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
        }
    }

    override fun onResume() {
        super.onResume()
        val list = NotificationListener.activeNotificationsList
        tvNotifications.text = if (list.isEmpty()) {
            "No recent notifications yet. Tap Alerts to enable."
        } else {
            list.take(4).joinToString("\n") { "• $it" }
        }
    }

    private fun launchApp(packageName: String) {
        packageManager.getLaunchIntentForPackage(packageName)?.let { startActivity(it) }
    }
}
