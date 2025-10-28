package com.example.btvn004

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.btvn004.R

class VerifyCodeActivity : AppCompatActivity() {

    private lateinit var btnNext: Button
    // Thêm TextView để hiển thị hướng dẫn
    private lateinit var tvInstruction: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_verify_code)

        // Đảm bảo ID này khớp với activity_verify_code.xml
        btnNext = findViewById(R.id.btn_next_verify)
        // Giả sử có 1 TextView để hiển thị hướng dẫn
        tvInstruction = findViewById(R.id.tv_verify_instruction)

        val email = DataHolder.userEmail

        if (email.isNullOrEmpty()) {
            Toast.makeText(this, "Lỗi: Không tìm thấy Email người dùng.", Toast.LENGTH_LONG).show()
            // Quay về màn hình quên mật khẩu nếu thiếu email
            startActivity(Intent(this, ForgetPasswordActivity::class.java))
            finish()
            return
        }

        // Cập nhật hướng dẫn cho người dùng
        tvInstruction.text = "Chúng tôi đã gửi hướng dẫn khôi phục mật khẩu đến email:\n$email\n\nVui lòng kiểm tra hộp thư (cả thư mục Spam) và nhấp vào liên kết để tiếp tục."


        btnNext.setOnClickListener {
            // Trong flow mô phỏng này, nhấn NEXT cho phép người dùng giả lập
            // việc đã nhận được link và chuyển sang màn hình đặt mật khẩu mới.
            Toast.makeText(this, "Chuyển sang màn hình đặt mật khẩu...", Toast.LENGTH_SHORT).show()

            // ĐIỀU HƯỚNG: Chuyển sang màn hình đặt mật khẩu
            val intent = Intent(this, ResetPasswordActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
