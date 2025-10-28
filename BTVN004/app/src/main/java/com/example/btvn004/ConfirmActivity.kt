package com.example.btvn004

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ConfirmActivity : AppCompatActivity() {

    private lateinit var tvEmail: TextView
    private lateinit var btnSubmit: Button

    // Giả định DataHolder đã được tạo như sau:
    // object DataHolder { var userEmail: String? = null }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Liên kết với layout activity_confirm.xml của bạn
        setContentView(R.layout.activity_confirm)

        // ID View (Kiểm tra lại trong activity_confirm.xml của bạn)
        tvEmail = findViewById(R.id.tv_confirm_email)
        btnSubmit = findViewById(R.id.btn_submit)

        // NHẬN VÀ HIỂN THỊ DỮ LIỆU EMAIL TỪ DataHolder
        val email = DataHolder.userEmail ?: "Email không có"

        // Hiển thị email đã gửi hướng dẫn reset mật khẩu
        tvEmail.text = email

        // Loại bỏ tvPassword vì không cần thiết cho flow reset Firebase

        btnSubmit.setOnClickListener {
            // Thông báo
            Toast.makeText(this, "Vui lòng kiểm tra email để đặt lại mật khẩu.", Toast.LENGTH_LONG).show()

            // Điều hướng QUAY LẠI màn hình Đăng nhập chính (MainActivity)
            val intent = Intent(this, MainActivity::class.java)
            // Cờ để dọn dẹp stack và đưa MainActivity lên đầu
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish() // Đóng ConfirmActivity hiện tại
        }
    }
}
