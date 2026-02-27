package com.example.chargeralarmapp

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.media.MediaPlayer
import android.net.Uri
import android.preference.PreferenceManager
import android.util.Log

class PowerReceiver : BroadcastReceiver() {

    companion object {
        var mediaPlayer: MediaPlayer? = null
    }

    override fun onReceive(context: Context, intent: Intent) {

        if (intent.action == Intent.ACTION_POWER_DISCONNECTED) {

            val prefs = PreferenceManager.getDefaultSharedPreferences(context)
            val enabled = prefs.getBoolean("enabled", false)

            if (enabled) {
                val serviceIntent = Intent(context, AlarmService::class.java)
                context.startForegroundService(serviceIntent)
            }
        }
    }
}
