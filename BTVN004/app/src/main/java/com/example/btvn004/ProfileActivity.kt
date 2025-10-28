package com.example.btvn004

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast // BỔ SUNG IMPORT TOAST
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

class ProfileActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var tvProfileName: TextView
    private lateinit var tvProfileEmail: TextView
    private lateinit var btnLogout: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Liên kết với layout file của bạn: activity_profile.xml
        setContentView(R.layout.activity_profile)

        auth = Firebase.auth

        // Giả sử bạn có các View ID sau trong activity_profile.xml
        tvProfileName = findViewById(R.id.tv_profile_name)
        tvProfileEmail = findViewById(R.id.tv_profile_email)
        btnLogout = findViewById(R.id.btn_logout)

        displayUserProfile()

        btnLogout.setOnClickListener {
            signOutUser()
        }
    }

    private fun displayUserProfile() {
        val user = auth.currentUser
        if (user != null) {
            // Lấy email
            tvProfileEmail.text = "Email: ${user.email ?: "Không có Email"}"

            // Lấy tên hiển thị: Nếu có tên (displayName) thì dùng, nếu không thì hiển thị email
            val userName = user.displayName
            if (userName.isNullOrEmpty()) {
                tvProfileName.text = "Xin chào, ${user.email?.substringBefore("@") ?: "Người dùng"}"
            } else {
                tvProfileName.text = "Xin chào, $userName"
            }
        } else {
            // Nếu không có người dùng (trường hợp hiếm, nhưng cần thiết)
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }

    private fun signOutUser() {
        auth.signOut()
        Toast.makeText(this, "Đã đăng xuất thành công.", Toast.LENGTH_SHORT).show()

        // Điều hướng về màn hình đăng nhập (MainActivity)
        val intent = Intent(this, MainActivity::class.java)
        // Xóa tất cả các Activity trước đó để không thể quay lại Profile
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}
