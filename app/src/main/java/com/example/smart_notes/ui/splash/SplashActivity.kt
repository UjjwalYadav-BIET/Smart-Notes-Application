package com.example.smart_notes.ui.splash

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.smart_notes.MainActivity
import com.example.smart_notes.R
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@SuppressLint("CustomSplashScreen") // Suppress the warning about the new Android 12 API for now
@AndroidEntryPoint
class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Use coroutines to add a delay
        lifecycleScope.launch {
            // Wait for 2 seconds (2000 milliseconds)
            delay(2000)

            // Navigate to MainActivity
            val intent = Intent(this@SplashActivity, MainActivity::class.java)
            startActivity(intent)

            // Finish this activity so the user can't go back to it
            finish()
        }
    }
}