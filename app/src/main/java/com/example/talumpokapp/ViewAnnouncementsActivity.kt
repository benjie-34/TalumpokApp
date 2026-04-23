package com.example.talumpokapp

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley

class ViewAnnouncementsActivity : AppCompatActivity() {

    // Change this IP to your computer's IP (e.g., 192.168.1.XX or 10.0.2.2 for emulator)
    private val url = "http://192.168.1.25/talumpok_app/get_announcements.php"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_announcements)

        val display = findViewById<TextView>(R.id.viewAnnouncements)

        // Fetch data from Database instead of hardcoded string
        val queue = Volley.newRequestQueue(this)
        val stringRequest = StringRequest(
            Request.Method.GET, url,
            { response ->
                display.text = response
            },
            { error ->
                Toast.makeText(this, "Error: ${error.message}", Toast.LENGTH_SHORT).show()
                display.text = "Failed to load announcements."
            })

        queue.add(stringRequest)
    }
}