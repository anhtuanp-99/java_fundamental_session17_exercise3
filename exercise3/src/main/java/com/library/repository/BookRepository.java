package main.java.com.library.repository;

import main.java.com.library.constant.AppConstants;
import main.java.com.library.entity.Book;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository (DAO) chịu trách nhiệm truy xuất cơ sở dữ liệu.
 * Mỗi phương thức tương ứng với một stored procedure hoặc function.
 */
public class BookRepository {

    private Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("PostgreSQL Driver not found!", e);
        }
        return DriverManager.getConnection(
                AppConstants.DB_URL,
                AppConstants.DB_USER,
                AppConstants.DB_PASSWORD
        );
    }

    // ===================== 1. KIỂM TRA SÁCH TỒN TẠI =====================

    /**
     * Kiểm tra sách đã tồn tại chưa (dựa trên title + author).
     * Dùng function check_book_exists(p_title, p_author) trả về TRUE/FALSE.
     */
    public boolean existsByTitleAndAuthor(String title, String author) throws SQLException {
        String sql = "SELECT * FROM check_book_exists(?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, title);
            ps.setString(2, author);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getBoolean("exists_flag");
                }
                return false;
            }
        }
    }

    // ===================== 2. THÊM SÁCH =====================

    /**
     * Gọi stored procedure add_book(p_title, p_author, p_published_year, p_price).
     */
    public void addBook(Book book) throws SQLException {
        String sql = "CALL add_book(?, ?, ?, ?)";
        try (Connection conn = getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {
            cs.setString(1, book.getTitle());
            cs.setString(2, book.getAuthor());
            cs.setInt(3, book.getPublishedYear());
            cs.setBigDecimal(4, book.getPrice());
            cs.execute();
        }
    }

    // ===================== 3. CẬP NHẬT SÁCH =====================

    /**
     * Gọi stored procedure update_book(p_id, p_title, p_author, p_published_year, p_price).
     */
    public void updateBook(Book book) throws SQLException {
        String sql = "CALL update_book(?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {
            cs.setInt(1, book.getId());
            cs.setString(2, book.getTitle());
            cs.setString(3, book.getAuthor());
            cs.setInt(4, book.getPublishedYear());
            cs.setBigDecimal(5, book.getPrice());
            cs.execute();
        }
    }

    // ===================== 4. XÓA SÁCH =====================

    /**
     * Gọi stored procedure delete_book(p_id).
     */
    public void deleteBook(int id) throws SQLException {
        String sql = "CALL delete_book(?)";
        try (Connection conn = getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {
            cs.setInt(1, id);
            cs.execute();
        }
    }

    // ===================== 5. TÌM THEO TÁC GIẢ =====================

    /**
     * Gọi function find_books_by_author(p_author) – trả về bảng.
     */
    public List<Book> findBooksByAuthor(String author) throws SQLException {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM find_books_by_author(?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, author);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    books.add(new Book(
                            rs.getInt("book_id"),
                            rs.getString("book_title"),
                            rs.getString("book_author"),
                            rs.getInt("book_year"),
                            rs.getBigDecimal("book_price")
                    ));
                }
            }
        }
        return books;
    }

    // ===================== 6. LIỆT KÊ TẤT CẢ =====================

    /**
     * Gọi function list_books() – trả về bảng.
     */
    public List<Book> listAllBooks() throws SQLException {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM list_books()";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                books.add(new Book(
                        rs.getInt("book_id"),
                        rs.getString("book_title"),
                        rs.getString("book_author"),
                        rs.getInt("book_year"),
                        rs.getBigDecimal("book_price")
                ));
            }
        }
        return books;
    }

    // ===================== 7. TÌM THEO ID (cho update/delete) =====================

    /**
     * Tìm sách theo ID (dùng câu lệnh SELECT trực tiếp).
     * @return Book nếu tìm thấy, ngược lại null.
     */
    public Book findById(int id) throws SQLException {
        String sql = "SELECT id, title, author, published_year, price FROM books WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Book(
                            rs.getInt("id"),
                            rs.getString("title"),
                            rs.getString("author"),
                            rs.getInt("published_year"),
                            rs.getBigDecimal("price")
                    );
                }
            }
        }
        return null;
    }
}