// File: TextDetailActivity.kt

package com.example.btvn03

import android.os.Build
import android.os.Bundle
import android.text.Html
import android.widget.TextView // LỖI 'Unresolved reference 'TextView' đã được sửa

import androidx.appcompat.app.AppCompatActivity
import com.example.btvn03.R

class TextDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_text_detail)

        val tvStyledText = findViewById<TextView>(R.id.tvStyledText)

        val htmlText = "The quick <font color='#8B4513'><b>Brown</b></font> fox jumps <font color='#000000'><b>over</b></font> the <i><font color='#888888'>lazy dog.</font></i>"

        // LỖI 'Build' và 'Html' đã được sửa
        tvStyledText.text = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            Html.fromHtml(htmlText, Html.FROM_HTML_MODE_LEGACY)
        } else {
            @Suppress("DEPRECATION")
            Html.fromHtml(htmlText)
        }
    }
}