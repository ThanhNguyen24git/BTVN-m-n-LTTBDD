package com.example.btvn004

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

class ForgetPasswordActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var etEmail: EditText
    private lateinit var btnNext: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forget_password)

        // Khởi tạo Firebase Auth
        auth = Firebase.auth

        // Ánh xạ View
        // Đảm bảo các ID này (et_email, btn_next_forget) khớp với activity_forget_password.xml
        etEmail = findViewById(R.id.et_email)
        btnNext = findViewById(R.id.btn_next_forget)

        btnNext.setOnClickListener {
            val email = etEmail.text.toString().trim()

            // Kiểm tra tính hợp lệ cơ bản của email
            if (email.isNotEmpty() && email.contains("@")) {
                sendPasswordReset(email)
            } else {
                etEmail.error = "Vui lòng nhập Email hợp lệ"
            }
        }
    }

    private fun sendPasswordReset(email: String) {
        // Vô hiệu hóa nút để tránh gửi nhiều lần
        btnNext.isEnabled = false

        // GỌI HÀM FIREBASE ĐỂ GỬI EMAIL RESET
        auth.sendPasswordResetEmail(email)
            .addOnCompleteListener { task ->
                btnNext.isEnabled = true // Kích hoạt lại nút

                if (task.isSuccessful) {
                    // Thành công: Lưu email và chuyển màn hình
                    DataHolder.userEmail = email
                    Toast.makeText(this, "Đã gửi hướng dẫn khôi phục mật khẩu đến email. Vui lòng kiểm tra hộp thư!", Toast.LENGTH_LONG).show()

                    // Chuyển sang VerifyCodeActivity (Để thông báo cho người dùng)
                    val intent = Intent(this, VerifyCodeActivity::class.java)
                    startActivity(intent)

                } else {
                    // Thất bại: Thông báo lỗi từ Firebase
                    val errorMessage = task.exception?.message ?: "Lỗi không xác định."
                    Toast.makeText(this, "Lỗi: Không thể gửi email reset. $errorMessage", Toast.LENGTH_LONG).show()
                }
            }
    }
}
