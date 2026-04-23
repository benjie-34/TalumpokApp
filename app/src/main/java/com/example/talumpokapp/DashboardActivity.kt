package com.example.talumpokapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        findViewById<Button>(R.id.announcementsBtn).setOnClickListener {
            startActivity(Intent(this, AnnouncementsActivity::class.java))
        }

        findViewById<Button>(R.id.transportBtn).setOnClickListener {
            startActivity(Intent(this, TransportActivity::class.java))
        }

        findViewById<Button>(R.id.reportBtn).setOnClickListener {
            startActivity(Intent(this, ReportIssueActivity::class.java))
        }

        findViewById<Button>(R.id.viewAnnouncementsBtn).setOnClickListener {
            startActivity(Intent(this, ViewAnnouncementsActivity::class.java))
        }

        findViewById<Button>(R.id.requestBtn).setOnClickListener {
            startActivity(Intent(this, RequestActivity::class.java))
        }
    }
}