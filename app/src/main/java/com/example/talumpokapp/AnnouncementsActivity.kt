package com.example.talumpokapp

import android.os.Bundle
import android.util.Log
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.DefaultRetryPolicy
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley

class AnnouncementsActivity : AppCompatActivity() {

    lateinit var input: EditText
    lateinit var addBtn: Button
    lateinit var display: TextView

    // Updated to your correct computer IP: 192.168.19.16
    private val url = "http://192.168.1.25/talumpok_app/add_announcement.php"
    private val fetchUrl = "http://192.168.1.25/talumpok_app/get_announcements.php"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_announcements)

        input = findViewById(R.id.inputAnnouncement)
        addBtn = findViewById(R.id.addBtn)
        display = findViewById(R.id.announcements)

        // Load existing announcements on start
        loadAnnouncements()

        addBtn.setOnClickListener {
            addAnnouncement()
        }
    }

    private fun loadAnnouncements() {
        val stringRequest = StringRequest(Request.Method.GET, fetchUrl,
            { response ->
                display.text = response
            },
            { error ->
                val errorMsg = error.message ?: "Check if server is running at 192.168.19.16"
                Log.e("FetchError", "Error: $errorMsg")
                Toast.makeText(this, "Failed to load: $errorMsg", Toast.LENGTH_SHORT).show()
            })
        
        val queue = Volley.newRequestQueue(this)
        queue.add(stringRequest)
    }

    private fun addAnnouncement() {
        val text = input.text.toString().trim()

        if (text.isEmpty()) {
            Toast.makeText(this, "Enter announcement", Toast.LENGTH_SHORT).show()
            return
        }

        val stringRequest = object : StringRequest(Request.Method.POST, url,
            { response ->
                Log.d("AnnouncementResponse", response)
                if (response.contains("success", ignoreCase = true)) {
                    input.text.clear()
                    Toast.makeText(this, "Announcement added successfully", Toast.LENGTH_SHORT).show()
                    loadAnnouncements()
                } else {
                    Toast.makeText(this, "Server: $response", Toast.LENGTH_LONG).show()
                }
            },
            { error ->
                val errorMessage = error.message ?: "Connection Error (Check IP 192.168.19.16)"
                Log.e("AnnouncementError", "Error: $errorMessage")
                Toast.makeText(this, "Error: $errorMessage", Toast.LENGTH_SHORT).show()
            }) {
            override fun getParams(): Map<String, String> {
                val params = HashMap<String, String>()
                params["message"] = text
                params["content"] = text
                return params
            }
        }

        stringRequest.retryPolicy = DefaultRetryPolicy(
            10000,
            DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
            DefaultRetryPolicy.DEFAULT_BACKOFF_MULT
        )

        val queue = Volley.newRequestQueue(this)
        queue.add(stringRequest)
    }
}
