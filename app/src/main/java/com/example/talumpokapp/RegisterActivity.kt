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

class RegisterActivity : AppCompatActivity() {

    lateinit var name: EditText
    lateinit var email: EditText
    lateinit var password: EditText
    lateinit var registerBtn: Button

    // Use 10.0.2.2 for Emulator. Use your PC IP (e.g. 192.168.x.x) for physical phone.
    private val url = "http://192.168.1.25/talumpok_app/register.php"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        name = findViewById(R.id.name)
        email = findViewById(R.id.email)
        password = findViewById(R.id.password)
        registerBtn = findViewById(R.id.registerBtn)

        registerBtn.setOnClickListener {
            registerUser()
        }
    }

    private fun registerUser() {
        val uName = name.text.toString().trim()
        val uEmail = email.text.toString().trim()
        val uPass = password.text.toString().trim()

        if (uName.isEmpty() || uEmail.isEmpty() || uPass.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val stringRequest = object : StringRequest(Request.Method.POST, url,
            { response ->
                Log.d("RegisterResponse", response)
                Toast.makeText(this, response, Toast.LENGTH_LONG).show()
                if (response.contains("success", ignoreCase = true)) {
                    finish()
                }
            },
            { error ->
                val errorMessage = when {
                    error.message != null -> error.message
                    error.networkResponse != null -> "Status Code: ${error.networkResponse.statusCode}"
                    else -> "Connection Error (Check if server is running and URL is correct)"
                }
                Log.e("RegisterError", "Error: $errorMessage")
                Toast.makeText(this, "Error: $errorMessage", Toast.LENGTH_SHORT).show()
            }) {
            override fun getParams(): Map<String, String> {
                val params = HashMap<String, String>()
                params["name"] = uName
                params["email"] = uEmail
                params["password"] = uPass
                return params
            }
        }

        // Add retry policy to handle slow local server responses
        stringRequest.retryPolicy = DefaultRetryPolicy(
            10000,
            DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
            DefaultRetryPolicy.DEFAULT_BACKOFF_MULT
        )

        val queue = Volley.newRequestQueue(this)
        queue.add(stringRequest)
    }
}