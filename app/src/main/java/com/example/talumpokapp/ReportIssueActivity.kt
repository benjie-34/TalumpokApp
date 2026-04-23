package com.example.talumpokapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.DefaultRetryPolicy
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley

class ReportIssueActivity : AppCompatActivity() {

    lateinit var issue: EditText
    lateinit var submitBtn: Button


    private val url = "http://192.168.1.25/talumpok_app/report_issue.php"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_report)

        issue = findViewById(R.id.issue)
        submitBtn = findViewById(R.id.submitBtn)

        submitBtn.setOnClickListener {
            submitReport()
        }
    }

    private fun submitReport() {
        val issueText = issue.text.toString().trim()

        if (issueText.isEmpty()) {
            Toast.makeText(this, "Please describe the issue", Toast.LENGTH_SHORT).show()
            return
        }

        val stringRequest = object : StringRequest(Request.Method.POST, url,
            { response ->
                Toast.makeText(this, response, Toast.LENGTH_LONG).show()
                if (response.contains("success", ignoreCase = true)) {
                    issue.text.clear()
                }
            },
            { error ->
                Toast.makeText(this, "Error: ${error.message ?: "Connection failure"}", Toast.LENGTH_SHORT).show()
            }) {
            override fun getParams(): Map<String, String> {
                val params = HashMap<String, String>()
                params["issue"] = issueText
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
