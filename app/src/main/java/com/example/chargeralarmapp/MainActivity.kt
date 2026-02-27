package com.example.chargeralarmapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.chargeralarmapp.databinding.ActivityMainBinding
import android.preference.PreferenceManager

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ✅ Initialize ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val prefs = PreferenceManager.getDefaultSharedPreferences(this)

        binding.btnEnable.setOnClickListener {

            prefs.edit().putBoolean("enabled", true).apply()

            // Stop alarm if already ringing
            stopService(Intent(this, AlarmService::class.java))
        }

        binding.btnChange.setOnClickListener {
            startActivity(Intent(this, ChangeAlarmActivity::class.java))
        }
    }
}