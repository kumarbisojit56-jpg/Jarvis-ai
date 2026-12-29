package com.jarvis.ai

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.speech.RecognizerIntent
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import java.util.Locale

class MainActivity : Activity() {

    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(30, 60, 30, 30)

        status = TextView(this)
        status.text = "JARVIS AI तैयार है!"
        status.textSize = 25f
        layout.addView(status)

        val button = Button(this)
        button.text = "🎤 बोलिए JARVIS"
        layout.addView(button)

        button.setOnClickListener {
            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
            intent.putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
            )
            intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "hi-IN")

            try {
                startActivityForResult(intent, 100)
            } catch (e: Exception) {
                Toast.makeText(this, "Voice recognition उपलब्ध नहीं है", Toast.LENGTH_LONG).show()
            }
        }

        setContentView(layout)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100 && resultCode == RESULT_OK) {
            val words = data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            val command = words?.firstOrNull()?.lowercase(Locale.getDefault()) ?: ""

            status.text = "आपने कहा: $command"

            when {command.contains("व्हाट्सएप") -> openApp("com.whatsapp")
    
                commandcommand.contains("इंस्टाग्राम") -> openApp("com.instagram.android")
                
                    .contains("यूट्यूब") -> openApp("com.google.android.youtube")
                command.contains("व्हाट्सएप") -> openApp("com.whatsapp")
                command.contains("क्रोम") -> openApp("com.android.chrome")
                command.contains("सेटिंग") -> startActivity(Intent(android.provider.Settings.ACTION_SETTINGS))
                else -> Toast.makeText(this, "यह कमांड अभी उपलब्ध नहीं है", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun openApp(packageName: String) {
        val launch = packageManager.getLaunchIntentForPackage(packageName)
        if (launch != null) startActivity(launch)
        else Toast.makeText(this, "यह ऐप फोन में नहीं मिला", Toast.LENGTH_SHORT).show()
    }
}
