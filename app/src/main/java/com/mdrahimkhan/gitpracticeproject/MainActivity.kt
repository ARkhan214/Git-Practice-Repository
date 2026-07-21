package com.mdrahimkhan.gitpracticeproject

import android.content.Intent
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.mdrahimkhan.gitpracticeproject.databinding.ActivityMainBinding
import com.mdrahimkhan.gitpracticeproject.databinding.ActivityNewBinding

class MainActivity : AppCompatActivity() {

    // ১. lateinit var দিয়ে বাইন্ডিং ভ্যারিয়েবল ডিক্লেয়ার করা
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ২. Layout Inflate করা
        binding = ActivityMainBinding.inflate(layoutInflater)

        // ৩. Root View টি setContentView এ পাস করা
        setContentView(binding.root)

        // ৪. এখন থেকে যেকোনো UI ইলিমেন্ট সরাসরি এক্সেস করা যাবে
        binding.btnNextActivity.setOnClickListener {
            navigateHome()
        }
        binding.btnNextActivity1.setOnClickListener {
            navigateToNewActivity()
        }
    }

    fun navigateHome(){
        val intent = Intent(this, HomeActivity::class.java)
        startActivity(intent)
    }

    fun navigateToNewActivity(){
        val intent = Intent(this, ActivityNewBinding::class.java)
        startActivity(intent)
    }
}