// File: MainActivity.kt

package com.example.btvn03

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

// >>> CÁC DÒNG IMPORT CẦN THIẾT KHẮC PHỤC LỖI BIÊN DỊCH <<<
import com.example.btvn03.R
import com.example.btvn03.TextDetailActivity
import com.example.btvn03.ImagesActivity
import com.example.btvn03.TextFieldActivity
import com.example.btvn03.RowLayoutActivity
// >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Text Detail
        findViewById<Button>(R.id.btnTextDetail).setOnClickListener {
            val intent = Intent(this, TextDetailActivity::class.java)
            startActivity(intent)
        }

        // 2. Images
        findViewById<Button>(R.id.btnImages).setOnClickListener {
            val intent = Intent(this, ImagesActivity::class.java)
            startActivity(intent)
        }

        // 3. TextField
        findViewById<Button>(R.id.btnTextField).setOnClickListener {
            val intent = Intent(this, TextFieldActivity::class.java)
            startActivity(intent)
        }

        // 4. Row Layout
        findViewById<Button>(R.id.btnRowLayout).setOnClickListener {
            val intent = Intent(this, RowLayoutActivity::class.java)
            startActivity(intent)
        }

        // Nút PasswordField và Column không cần chuyển màn hình (có thể bỏ qua hoặc xử lý khác)
        // findViewById<Button>(R.id.btnPasswordField).setOnClickListener { /* Logic */ }
    }
}