import com.example.btvn04.Book
import com.example.btvn04.Student
// <<<

object LibraryManager {
    // ... (The class usages inside this file should be correct now based on our previous fix)
    // 1. Dữ liệu khởi tạo (Yêu cầu 1 & 2)
    private val bookList = mutableListOf(
        Book("B001", "Sách 01", "Tác giả 1"), // SỬA: Bỏ `.kt` và backtick
        Book("B002", "Sách 02", "Tác giả 2"), // SỬA
        Book("B003", "Sách 03", "Tác giả 3"), // SỬA
        Book("B004", "Sách 04", "Tác giả 4")  // SỬA
    )

    private val studentList = mutableListOf(
        Student("SV001", "Nguyen Van A"),
        Student("SV002", "Nguyen Thi B"),
        Student("SV003", "Nguyen Van C")
    )

    // Khởi tạo trạng thái mượn sách ban đầu
    init {
        // A mượn B001
        borrowBookInternal(studentList.find { it.studentId == "SV001" }!!, bookList.find { it.bookId == "B001" }!!)
        // B mượn B003
        borrowBookInternal(studentList.find { it.studentId == "SV002" }!!, bookList.find { it.bookId == "B003" }!!)
    }

    // Biến lưu trữ sinh viên đang được chọn (mặc định là người đầu tiên)
    var currentStudent: Student = studentList.first()

    // Phương thức nội bộ để thực hiện logic mượn sách (không kiểm tra isAvailable)
    private fun borrowBookInternal(student: Student, book: Book) { // SỬA: Kiểu dữ liệu phải là Book
        book.isAvailable = false
        student.borrowedBooks.add(book)
    }

    // === CÁC PHƯƠNG THỨC CÔNG KHAI ===

    fun getAllBooks(): List<Book> = bookList.toList() // SỬA: Kiểu dữ liệu phải là Book
    fun getAllStudents(): List<Student> = studentList.toList()

    // 1. Đổi sinh viên
    fun changeCurrentStudent(studentId: String) {
        currentStudent = studentList.find { it.studentId == studentId } ?: studentList.first()
    }

    // 2. Xử lý Mượn/Trả Sách (Yêu cầu 3)
    fun toggleBookBorrowStatus(bookId: String): Boolean {
        val book = bookList.find { it.bookId == bookId } ?: return false

        if (currentStudent.borrowedBooks.contains(book)) {
            // Trường hợp 1: Sách đang được mượn bởi sinh viên này -> Thực hiện Trả
            currentStudent.borrowedBooks.remove(book)
            book.isAvailable = true
            return true
        } else {
            // Trường hợp 2: Sách chưa được mượn bởi sinh viên này -> Thực hiện Mượn (nếu sách có sẵn)
            if (book.isAvailable) {
                book.isAvailable = false
                currentStudent.borrowedBooks.add(book)
                return true
            }
            // Trường hợp 3: Sách đã được người khác mượn
            return false
        }
    }
}