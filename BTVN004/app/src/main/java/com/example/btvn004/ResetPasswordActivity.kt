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

class ResetPasswordActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var etNewPassword: EditText
    private lateinit var etConfirmPassword: EditText
    private lateinit var btnNext: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reset_password)

        // Khởi tạo Firebase Auth
        auth = Firebase.auth

        etNewPassword = findViewById(R.id.et_new_password)
        etConfirmPassword = findViewById(R.id.et_confirm_password)
        btnNext = findViewById(R.id.btn_next_reset)

        btnNext.setOnClickListener {
            val newPass = etNewPassword.text.toString()
            val confirmPass = etConfirmPassword.text.toString()

            if (newPass.length < 6) {
                etNewPassword.error = "Mật khẩu phải có ít nhất 6 ký tự"
            } else if (newPass != confirmPass) {
                etConfirmPassword.error = "Mật khẩu xác nhận không khớp"
            } else {
                // Gọi hàm đặt lại mật khẩu qua Firebase
                // Lưu ý: Trong kịch bản thực tế, Firebase xử lý việc này qua link trong email reset.
                // Ở đây, chúng ta sẽ gửi yêu cầu reset sử dụng email đã lưu.
                resetPasswordWithFirebase(newPass)
            }
        }
    }

    private fun resetPasswordWithFirebase(newPassword: String) {
        val email = DataHolder.userEmail

        if (email.isNullOrEmpty()) {
            Toast.makeText(this, "Không tìm thấy Email người dùng. Vui lòng thử lại.", Toast.LENGTH_LONG).show()
            // Quay về màn hình Forget Password nếu không có email
            startActivity(Intent(this, ForgetPasswordActivity::class.java))
            finish()
            return
        }

        // Tạm thời, để đơn giản hóa flow: Chúng ta sẽ gửi lại email reset
        // để mô phỏng việc đặt lại mật khẩu sau khi xác nhận.
        // *Cách làm tốt nhất là: dùng link reset mật khẩu trực tiếp từ email.*

        auth.sendPasswordResetEmail(email)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Toast.makeText(this, "Yêu cầu Reset Mật khẩu đã được gửi lại thành công. Vui lòng kiểm tra email và nhấp vào link để đặt mật khẩu mới.", Toast.LENGTH_LONG).show()

                    // LƯU DỮ LIỆU TẠM THỜI (đã không cần thiết với Firebase)
                    // DataHolder.newPassword = newPassword

                    // ĐIỀU HƯỚNG: Chuyển sang màn hình xác nhận (ConfirmActivity)
                    val intent = Intent(this, ConfirmActivity::class.java)
                    startActivity(intent)
                    finish() // Kết thúc màn hình này
                } else {
                    Toast.makeText(this, "Lỗi khi gửi yêu cầu reset: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
    }
}
