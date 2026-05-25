package com.example.a3

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity

class SecondActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val textView = findViewById<TextView>(R.id.textView3)
        textView.text = intent.getStringExtra("text2remember")
        
        val button = findViewById<Button>(R.id.button2)
        button.setOnClickListener {
            val intent = Intent(this@SecondActivity, MainActivity::class.java)
            intent.putExtra("text2remember", textView.text.toString())
            startActivity(intent)
        }
    }
}