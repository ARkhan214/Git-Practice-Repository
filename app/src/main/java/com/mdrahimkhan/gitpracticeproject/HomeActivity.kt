package com.mdrahimkhan.gitpracticeproject

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.mdrahimkhan.gitpracticeproject.databinding.ActivityHomeBinding
import com.mdrahimkhan.gitpracticeproject.databinding.ActivityMainBinding

class HomeActivity : AppCompatActivity() {

    // ১. lateinit var দিয়ে বাইন্ডিং ভ্যারিয়েবল ডিক্লেয়ার করা
    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        // ২. Layout Inflate করা
        binding = ActivityHomeBinding.inflate(layoutInflater)
        // ৩. Root View টি setContentView এ পাস করা
        setContentView(binding.root)

        binding.btnHome.setOnClickListener {
            navigateMainActivity()
        }

    }


    fun navigateMainActivity(){
        val intent = Intent(this, ActivityMainBinding::class.java)
        startActivity(intent)
        finish()
    }
}