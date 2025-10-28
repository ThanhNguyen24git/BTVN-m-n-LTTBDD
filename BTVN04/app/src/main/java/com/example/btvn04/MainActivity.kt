package com.example.btvn04

// Import cục bộ (Local Imports)
// R (Resource) đã nằm trong cùng package nên có thể không cần import, nhưng thêm vào để chắc chắn.
import BookAdapter
import LibraryManager
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.Locale

class MainActivity : AppCompatActivity() {

    // Khai báo ViewC
    private lateinit var etStudentName: EditText
    private lateinit var btnChange: Button
    private lateinit var btnBorrow: Button
    private lateinit var recyclerBooks: RecyclerView
    private lateinit var bookAdapter: BookAdapter

    // Hàm khởi tạo Activity
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Liên kết với layout XML
        setContentView(R.layout.activity_main)

        // Ánh xạ View (findViewById)
        etStudentName = findViewById(R.id.et_student_name)
        btnChange = findViewById(R.id.btn_change)
        btnBorrow = findViewById(R.id.btn_borrow)
        recyclerBooks = findViewById(R.id.recycler_books)

        // Thiết lập RecyclerView
        recyclerBooks.layoutManager = LinearLayoutManager(this)

        // Thiết lập Adapter ban đầu
        bookAdapter = BookAdapter(
            LibraryManager.getAllBooks(),
            LibraryManager.currentStudent,
            ::handleBookCheck // Truyền hàm xử lý mượn/trả
        )
        recyclerBooks.adapter = bookAdapter

        // Cập nhật giao diện lần đầu
        updateUI()

        // Xử lý sự kiện
        btnChange.setOnClickListener { showStudentSelectionDialog() }
        btnBorrow.setOnClickListener { handleBorrowButton() }
    }


    // Cập nhật tên sinh viên và danh sách sách
    private fun updateUI() {
        // Cập nhật tên sinh viên đang chọn
        etStudentName.setText(LibraryManager.currentStudent.name)

        // Tạo lại Adapter để Refresh (cách đơn giản nhất để cập nhật UI)
        bookAdapter = BookAdapter(
            LibraryManager.getAllBooks(),
            LibraryManager.currentStudent,
            ::handleBookCheck
        )
        recyclerBooks.adapter = bookAdapter
    }

    // Hàm xử lý khi CheckBox của sách được nhấn (Logic mượn/trả)
    private fun handleBookCheck(bookId: String) {
        // Gọi logic mượn/trả sách trong LibraryManager
        val result = LibraryManager.toggleBookBorrowStatus(bookId)

        if (result) {
            val book = LibraryManager.getAllBooks().find { it.bookId == bookId }
            val action = if (LibraryManager.currentStudent.borrowedBooks.contains(book)) "mượn" else "trả"
            Toast.makeText(this, "${action.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }} sách ${book?.title} thành công!", Toast.LENGTH_SHORT).show()
        } else {
            // Trường hợp thất bại (Sách đã bị người khác mượn)
            Toast.makeText(this, "Không thể mượn sách. Sách không có sẵn.", Toast.LENGTH_SHORT).show()
        }

        // Cập nhật lại UI sau khi logic đã chạy
        updateUI()
    }

    // Hàm xử lý nút "Thêm" (Nút xác nhận trạng thái)
    private fun handleBorrowButton() {
        // Logic Mượn/Trả đã nằm trong CheckBox, nút này chỉ để xác nhận
        Toast.makeText(this, "Đã xác nhận trạng thái sách mới của ${LibraryManager.currentStudent.name}", Toast.LENGTH_SHORT).show()
    }

    // Hiển thị dialog cho phép chọn sinh viên khác (Nút "Thay đổi")
    private fun showStudentSelectionDialog() {
        val studentNames = LibraryManager.getAllStudents().map { it.name }.toTypedArray()
        val studentIds = LibraryManager.getAllStudents().map { it.studentId }.toTypedArray()

        AlertDialog.Builder(this)
            .setTitle("Chọn Sinh viên")
            .setItems(studentNames) { dialog, which ->
                // Thay đổi sinh viên hiện tại
                val selectedStudentId = studentIds[which]
                LibraryManager.changeCurrentStudent(selectedStudentId)

                // Cập nhật giao diện
                updateUI()
                Toast.makeText(this, "Đã chuyển sang sinh viên ${studentNames[which]}", Toast.LENGTH_SHORT).show()
                dialog.dismiss()
            }
            .show()
    }
}