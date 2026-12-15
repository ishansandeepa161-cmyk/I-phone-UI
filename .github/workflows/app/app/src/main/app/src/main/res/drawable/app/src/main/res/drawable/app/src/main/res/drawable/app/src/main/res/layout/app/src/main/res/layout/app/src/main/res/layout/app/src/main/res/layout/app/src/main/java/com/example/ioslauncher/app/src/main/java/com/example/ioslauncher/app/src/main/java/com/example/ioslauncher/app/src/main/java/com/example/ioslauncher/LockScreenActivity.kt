package com.example.ioslauncher

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class LockScreenActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lock)

        findViewById<Button>(R.id.btn_unlock).setOnClickListener {
            finish()
        }
    }
}
