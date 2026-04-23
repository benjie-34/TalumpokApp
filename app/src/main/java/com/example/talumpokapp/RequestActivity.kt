package com.example.talumpokapp

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.DefaultRetryPolicy
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley

class RequestActivity : AppCompatActivity() {

    // IMPORTANT: 10.0.2.2 only works for the Emulator.
    // Since you are using a physical phone, you MUST use your computer's IP address.
    // Replace '192.168.64.209' with your current IPv4 address from 'ipconfig'.
    private val url = "http://192.168.1.25/talumpok_app/request_document.php"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_request)

        findViewById<Button>(R.id.btnCertification).setOnClickListener {
            sendRequest("Barangay Certification")
        }

        findViewById<Button>(R.id.btnClearance).setOnClickListener {
            sendRequest("Barangay Clearance")
        }

        findViewById<Button>(R.id.btnIndigency).setOnClickListener {
            sendRequest("Barangay Certificate of Indigency")
        }
    }

    private fun sendRequest(documentType: String) {
        val stringRequest = object : StringRequest(Method.POST, url,
            { response ->
                Toast.makeText(this, response, Toast.LENGTH_LONG).show()
            },
            { error ->
                val errorMessage = error.message ?: "Connection failure (Check IP and Server)"
                Toast.makeText(this, "Error: $errorMessage", Toast.LENGTH_SHORT).show()
            }) {
            override fun getParams(): Map<String, String> {
                val params = HashMap<String, String>()
                params["document_type"] = documentType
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