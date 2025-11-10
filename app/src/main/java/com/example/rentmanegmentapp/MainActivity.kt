package com.example.rentmanegmentapp

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
            setContentView(R.layout.main_activity)

        val nextButton = findViewById<Button>(R.id.btnNext)

        nextButton.setOnClickListener {
            val intent = Intent(this, RentDetailsActivity::class.java)
            startActivity(intent)
            nextButton.setOnClickListener {
                val intent = Intent(this, RentDetailsActivity::class.java)
                intent.putExtra("TENANT_NAME", "Peter") // send data
                startActivity(intent)
            }
        }
    }
}
