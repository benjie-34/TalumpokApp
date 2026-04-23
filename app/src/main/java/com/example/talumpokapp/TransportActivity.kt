package com.example.talumpokapp

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.DefaultRetryPolicy
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley

class TransportActivity : AppCompatActivity() {

    lateinit var name: EditText
    lateinit var location: EditText
    lateinit var submitBtn: Button

    // Use 10.0.2.2 for Emulator. Use your PC IP (e.g. 192.168.x.x) for physical phone.
    private val url = "http://192.168.1.25/talumpok_app/request_transport.php"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_transport)

        name = findViewById(R.id.name)
        location = findViewById(R.id.location)
        submitBtn = findViewById(R.id.submitBtn)

        submitBtn.setOnClickListener {
            submitTransportRequest()
        }
    }

    private fun submitTransportRequest() {
        val uName = name.text.toString().trim()
        val uLocation = location.text.toString().trim()

        // Example: If you have more fields, get them here
        // val userEmail = "user@example.com" // You might get this from a Session or Login data
        // val destinationInput = destinationField.text.toString()

        if (uName.isEmpty() || uLocation.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val stringRequest = object : StringRequest(
            Request.Method.POST, url,
            { response ->
                Log.d("TransportResponse", response)
                Toast.makeText(this, response, Toast.LENGTH_LONG).show()
                if (response.contains("success", ignoreCase = true)) {
                    name.text.clear()
                    location.text.clear()
                }
            },
            { error ->
                val errorMessage = error.message ?: "Connection failure"
                Toast.makeText(this, "Error: $errorMessage", Toast.LENGTH_SHORT).show()
            }) {

            // THIS IS WHERE YOU PUT THE PARAMS
            override fun getParams(): Map<String, String> {
                val params = HashMap<String, String>()

                // These keys (on the left) MUST match your $_POST keys in PHP
                params["user_email"] =
                    uName // Using uName as placeholder for email based on your list
                params["pickup_location"] = uLocation
                params["destination"] = "Brgy Hall" // Replace with your actual destination variable
                params["request_date"] = "2023-10-27" // Replace with your actual date variable

                return params
            }
        }

        // ... rest of the code (RetryPolicy and Queue)
        stringRequest.retryPolicy = DefaultRetryPolicy(
            10000,
            DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
            DefaultRetryPolicy.DEFAULT_BACKOFF_MULT
        )

        val queue = Volley.newRequestQueue(this)
        queue.add(stringRequest)
    }
}