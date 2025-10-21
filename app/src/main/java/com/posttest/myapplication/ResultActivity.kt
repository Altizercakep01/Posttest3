package com.posttest.myapplication

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)


        val tvResultFullName = findViewById<TextView>(R.id.tvResultFullName)
        val tvResultUsername = findViewById<TextView>(R.id.tvResultUsername)
        val tvResultAge = findViewById<TextView>(R.id.tvResultAge)
        val tvResultEmail = findViewById<TextView>(R.id.tvResultEmail)
        val tvResultGender = findViewById<TextView>(R.id.tvResultGender)


        val fullName = intent.getStringExtra("EXTRA_FULL_NAME")
        val username = intent.getStringExtra("EXTRA_USERNAME")
        val age = intent.getStringExtra("EXTRA_AGE")
        val email = intent.getStringExtra("EXTRA_EMAIL")
        val gender = intent.getStringExtra("EXTRA_GENDER")


        tvResultFullName.text = fullName
        tvResultUsername.text = username
        tvResultAge.text = age
        tvResultEmail.text = email
        tvResultGender.text = gender
    }
}