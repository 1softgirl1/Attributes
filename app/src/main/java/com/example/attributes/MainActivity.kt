package com.example.attributes

import android.graphics.Color
import android.os.Bundle
import android.util.TypedValue
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val black_txt: Button = findViewById(R.id.black_txt)
        val size_8sp: Button = findViewById(R.id.size_8sp)
        val white_bg: Button = findViewById(R.id.white_bg)
        val red_txt: Button = findViewById(R.id.red_txt)
        val size_24sp: Button = findViewById(R.id.size_24sp)
        val yellow_bgr: Button = findViewById(R.id.yellow_bg)

        val editText: EditText = findViewById(R.id.editText)

        black_txt.setOnClickListener {
            editText.setTextColor(Color.BLACK);
        }
        red_txt.setOnClickListener {
            editText.setTextColor(Color.RED);
        }

        size_8sp.setOnClickListener {
            editText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 8F)
        }
        size_24sp.setOnClickListener {
            editText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 24F)
        }

        white_bg.setOnClickListener {
            editText.setBackgroundColor(Color.WHITE)
        }
        yellow_bgr.setOnClickListener {
            editText.setBackgroundColor(Color.YELLOW)
        }

    }
}