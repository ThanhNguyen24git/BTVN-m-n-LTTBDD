import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import androidx.recyclerview.widget.RecyclerView
import com.example.btvn04.R // Phải có R để nhận diện ID layout

// >>> Bổ sung Import cục bộ (LOCAL IMPORTS)
import com.example.btvn04.Book
import com.example.btvn04.Student
// <<<

class BookAdapter(
    // Danh sách sách
    private val books: List<Book>,
    // Sinh viên hiện tại
    private val student: Student,
    // Callback xử lý mượn/trả
    private val onBookChecked: (bookId: String) -> Unit
) : RecyclerView.Adapter<BookAdapter.BookViewHolder>() {

    // Lưu trữ các sách đã chọn/bị bỏ chọn trong lần nhấn cuối cùng
    private val selectedBookIds = mutableSetOf<String>()

    class BookViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val checkBox: CheckBox = view.findViewById(R.id.checkbox_book)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_book, parent, false)
        return BookViewHolder(view)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        val book = books[position]

        // 1. Cập nhật tên sách
        holder.checkBox.text = "${book.title} (ID: ${book.bookId})"

        // 2. Kiểm tra trạng thái hiện tại (Sách đang được sinh viên này mượn?)
        val isCurrentlyBorrowedByStudent = student.borrowedBooks.contains(book)
        holder.checkBox.isChecked = isCurrentlyBorrowedByStudent

        // 3. Xử lý logic khi nhấn CheckBox
        holder.checkBox.setOnCheckedChangeListener(null) // Xóa listener cũ
        holder.checkBox.isChecked = isCurrentlyBorrowedByStudent

        holder.checkBox.setOnCheckedChangeListener { _, isChecked ->
            // Khi trạng thái thay đổi, gọi callback để xử lý logic (Mượn/Trả)
            onBookChecked(book.bookId)

            // Re-render adapter hoặc chỉ cập nhật UI, tùy thuộc vào cách bạn quản lý state.
            // Trong ví dụ này, chúng ta sẽ gọi updateUI() trong MainActivity sau khi thao tác.
        }

        // Vô hiệu hóa CheckBox nếu sách đã được người khác mượn
        if (!isCurrentlyBorrowedByStudent && !book.isAvailable) {
            holder.checkBox.isEnabled = false
            holder.checkBox.text = "${book.title} (ĐÃ MƯỢN)"
        } else {
            holder.checkBox.isEnabled = true
        }
    }

    override fun getItemCount() = books.size
}