package com.example.btvn004

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity // Đã đổi từ ComponentActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

// Màn hình Đăng nhập chính (sử dụng View System)
class MainActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var edtEmail: EditText
    private lateinit var edtPassword: EditText
    private lateinit var btnSignIn: Button
    private lateinit var tvForgotPassword: TextView
    private lateinit var btnSignUp: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Liên kết với file activity_main.xml
        setContentView(R.layout.activity_main)

        auth = Firebase.auth

        // Gán các View ID từ activity_main.xml
        // Bạn cần đảm bảo các ID này (edt_email, btn_sign_in, v.v.) có trong XML layout
        edtEmail = findViewById(R.id.edt_email)
        edtPassword = findViewById(R.id.edt_password)
        btnSignIn = findViewById(R.id.btn_sign_in)
        tvForgotPassword = findViewById(R.id.tv_forgot_password)
        btnSignUp = findViewById(R.id.btn_sign_up)

        // Tự động kiểm tra trạng thái đăng nhập
        if (auth.currentUser != null) {
            navigateToProfile()
            return
        }

        btnSignIn.setOnClickListener {
            val email = edtEmail.text.toString().trim()
            val password = edtPassword.text.toString()

            if (email.isNotEmpty() && password.isNotEmpty()) {
                signInUser(email, password)
            } else {
                Toast.makeText(this, "Vui lòng nhập đầy đủ Email và Mật khẩu.", Toast.LENGTH_SHORT).show()
            }
        }

        tvForgotPassword.setOnClickListener {
            // Chuyển sang màn hình Quên mật khẩu
            startActivity(Intent(this, ForgetPasswordActivity::class.java))
        }

        btnSignUp.setOnClickListener {
            // Chuyển sang màn hình Đăng ký (hoặc một hành động khác)
            Toast.makeText(this, "Chức năng Đăng ký chưa được triển khai.", Toast.LENGTH_SHORT).show()
            // Ví dụ, nếu bạn có SignUpActivity: startActivity(Intent(this, SignUpActivity::class.java))
        }
    }

    private fun signInUser(email: String, password: String) {
        btnSignIn.isEnabled = false // Vô hiệu hóa nút trong khi chờ
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) { task ->
                btnSignIn.isEnabled = true // Kích hoạt lại nút
                if (task.isSuccessful) {
                    // Đăng nhập thành công: Thông báo và Điều hướng
                    Toast.makeText(baseContext, "Đăng nhập thành công!", Toast.LENGTH_SHORT).show()
                    navigateToProfile()
                } else {
                    // Đăng nhập thất bại: Thông báo lỗi
                    Toast.makeText(baseContext, "Đăng nhập thất bại: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
    }

    private fun navigateToProfile() {
        val intent = Intent(this, ProfileActivity::class.java)
        startActivity(intent)
        finish() // Ngăn người dùng quay lại màn hình Login
    }
}
