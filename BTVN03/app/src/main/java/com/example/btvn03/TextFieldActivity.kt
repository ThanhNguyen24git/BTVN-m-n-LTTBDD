// File: TextFieldActivity.kt

package com.example.btvn03

import android.os.Bundle
import android.widget.EditText // LỖI 'EditText' đã được sửa
import android.widget.TextView // LỖI 'TextView' đã được sửa
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doOnTextChanged // LỖI 'doOnTextChanged' đã được sửa
import com.example.btvn03.R

class TextFieldActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_text_field)

        val etInput = findViewById<EditText>(R.id.etInput)
        val tvStatus = findViewById<TextView>(R.id.tvStatus)

        // LỖI 'doOnTextChanged' đã được sửa
        etInput.doOnTextChanged { text, start, before, count ->
            tvStatus.text = "Tự động cập nhật dữ liệu theo textfield: ${text}"
        }

        tvStatus.text = "Tự động cập nhật dữ liệu theo textfield"
    }
}