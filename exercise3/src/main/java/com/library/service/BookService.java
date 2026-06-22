package main.java.com.library.service;

import main.java.com.library.entity.Book;
import main.java.com.library.repository.BookRepository;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.Year;
import java.util.List;

/**
 * Service chứa logic nghiệp vụ và validation.
 * Gọi Repository để thao tác với CSDL.
 */
public class BookService {
    private final BookRepository repository;

    public BookService() {
        this.repository = new BookRepository();
    }

    // ---- 1. Thêm sách ----
    public void addBook(Book book) throws SQLException, IllegalArgumentException {
        // Validation
        if (book.getTitle() == null || book.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Tiêu đề sách không được để trống!");
        }
        if (book.getAuthor() == null || book.getAuthor().trim().isEmpty()) {
            throw new IllegalArgumentException("Tác giả không được để trống!");
        }
        int currentYear = Year.now().getValue();
        if (book.getPublishedYear() < 1000 || book.getPublishedYear() > currentYear) {
            throw new IllegalArgumentException("Năm xuất bản phải từ 1000 đến " + currentYear + "!");
        }
        if (book.getPrice() == null || book.getPrice().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Giá sách không được âm!");
        }

        // Kiểm tra trùng (title + author)
        if (repository.existsByTitleAndAuthor(book.getTitle().trim(), book.getAuthor().trim())) {
            throw new IllegalArgumentException("Sách \"" + book.getTitle() + "\" của tác giả \"" + book.getAuthor() + "\" đã tồn tại!");
        }

        // Chuẩn hóa dữ liệu
        book.setTitle(book.getTitle().trim());
        book.setAuthor(book.getAuthor().trim());

        repository.addBook(book);
    }

    // ---- 2. Cập nhật sách ----
    public void updateBook(Book book) throws SQLException, IllegalArgumentException {
        if (book.getId() <= 0) {
            throw new IllegalArgumentException("ID sách phải lớn hơn 0!");
        }
        if (book.getTitle() == null || book.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Tiêu đề sách không được để trống!");
        }
        if (book.getAuthor() == null || book.getAuthor().trim().isEmpty()) {
            throw new IllegalArgumentException("Tác giả không được để trống!");
        }
        int currentYear = Year.now().getValue();
        if (book.getPublishedYear() < 1000 || book.getPublishedYear() > currentYear) {
            throw new IllegalArgumentException("Năm xuất bản phải từ 1000 đến " + currentYear + "!");
        }
        if (book.getPrice() == null || book.getPrice().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Giá sách không được âm!");
        }

        // Kiểm tra sách tồn tại
        Book existing = repository.findById(book.getId());
        if (existing == null) {
            throw new IllegalArgumentException("Không tìm thấy sách có ID " + book.getId());
        }

        // Kiểm tra trùng (title + author) với sách khác
        if (!existing.getTitle().equalsIgnoreCase(book.getTitle().trim()) ||
                !existing.getAuthor().equalsIgnoreCase(book.getAuthor().trim())) {
            if (repository.existsByTitleAndAuthor(book.getTitle().trim(), book.getAuthor().trim())) {
                throw new IllegalArgumentException("Sách \"" + book.getTitle() + "\" của tác giả \"" + book.getAuthor() + "\" đã tồn tại!");
            }
        }

        // Chuẩn hóa
        book.setTitle(book.getTitle().trim());
        book.setAuthor(book.getAuthor().trim());

        repository.updateBook(book);
    }

    // ---- 3. Xóa sách ----
    public void deleteBook(int id) throws SQLException, IllegalArgumentException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID sách phải lớn hơn 0!");
        }
        Book existing = repository.findById(id);
        if (existing == null) {
            throw new IllegalArgumentException("Không tìm thấy sách có ID " + id);
        }
        repository.deleteBook(id);
    }

    // ---- 4. Tìm theo tác giả ----
    public List<Book> findBooksByAuthor(String author) throws SQLException, IllegalArgumentException {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Tác giả không được để trống!");
        }
        return repository.findBooksByAuthor(author.trim());
    }

    // ---- 5. Liệt kê tất cả ----
    public List<Book> listAllBooks() throws SQLException {
        return repository.listAllBooks();
    }

    // ---- 6. Tìm theo ID (cho UI) ----
    public Book findById(int id) throws SQLException {
        return repository.findById(id);
    }
}