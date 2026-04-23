package com.example.talumpokapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.DefaultRetryPolicy
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley

class LoginActivity : AppCompatActivity() {

    lateinit var email: EditText
    lateinit var password: EditText
    lateinit var loginBtn: Button
    lateinit var registerBtn: Button

    // Standardized IP to 192.168.19.16 to match your other working activities
    private val url = "http://192.168.1.25/talumpok_app/login.php"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Fixed: The ID in activity_login.xml is 'username', not 'email'
        email = findViewById(R.id.username)
        password = findViewById(R.id.password)
        loginBtn = findViewById(R.id.loginBtn)
        registerBtn = findViewById(R.id.registerBtn)

        loginBtn.setOnClickListener {
            loginUser()
        }

        registerBtn.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }

    private fun loginUser() {
        val uEmail = email.text.toString().trim()
        val uPass = password.text.toString().trim()

        if (uEmail.isEmpty() || uPass.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val stringRequest = object : StringRequest(Method.POST, url,
            { response ->
                Log.d("LoginResponse", response)
                if (response.contains("success", ignoreCase = true)) {
                    Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this, DashboardActivity::class.java))
                    finish()
                } else {
                    Toast.makeText(this, response, Toast.LENGTH_SHORT).show()
                }
            },
            { error ->
                val errorMessage = when {
                    error.message != null -> error.message
                    error.networkResponse != null -> "Status Code: ${error.networkResponse.statusCode}"
                    else -> "Connection Error (Check server and IP)"
                }
                Log.e("LoginError", "Error: $errorMessage")
                Toast.makeText(this, "Error: $errorMessage", Toast.LENGTH_SHORT).show()
            }) {
            override fun getParams(): Map<String, String> {
                val params = HashMap<String, String>()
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