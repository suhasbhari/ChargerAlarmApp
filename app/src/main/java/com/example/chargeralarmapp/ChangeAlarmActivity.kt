package com.example.chargeralarmapp

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.chargeralarmapp.databinding.ActivityChangeAlarmBinding
import android.preference.PreferenceManager

class ChangeAlarmActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChangeAlarmBinding
    private val PICK_AUDIO = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityChangeAlarmBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val prefs = PreferenceManager.getDefaultSharedPreferences(this)

        val savedUri = prefs.getString("alarmUri", null)
        binding.tvFileName.text = savedUri ?: "No File Selected"

        binding.btnChooseFile.setOnClickListener {

            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                type = "audio/*"
                addCategory(Intent.CATEGORY_OPENABLE)
                flags = Intent.FLAG_GRANT_READ_URI_PERMISSION or
                        Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION
            }

            startActivityForResult(intent, PICK_AUDIO)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == PICK_AUDIO && resultCode == Activity.RESULT_OK) {

            val uri: Uri? = data?.data

            if (uri != null) {

                // 🔥 Persist permission (VERY IMPORTANT for Android 13)
                contentResolver.takePersistableUriPermission(
                    uri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                )

                val prefs = PreferenceManager.getDefaultSharedPreferences(this)
                prefs.edit().putString("alarmUri", uri.toString()).apply()

                binding.tvFileName.text = uri.lastPathSegment
            }
        }
    }
}