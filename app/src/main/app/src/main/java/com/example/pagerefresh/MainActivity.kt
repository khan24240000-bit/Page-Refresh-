package com.example.pagerefresh

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val button = Button(this)
        button.text = "Page Refresh"
        button.textSize = 22f
        button.setOnClickListener {
            Toast.makeText(this, "Page Refreshed!", Toast.LENGTH_SHORT).show()
        }
        setContentView(button)
    }
}
