package main.java.com.library.ui;

import main.java.com.library.entity.Book;
import main.java.com.library.service.BookService;
import main.java.com.library.util.InputHelper;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class Main {
    private static final BookService service = new BookService();

    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            choice = InputHelper.readInt("Lựa chọn của bạn: ", 1, 6);
            switch (choice) {
                case 1 -> addBook();
                case 2 -> updateBook();
                case 3 -> deleteBook();
                case 4 -> findBooksByAuthor();
                case 5 -> listAllBooks();
                case 6 -> System.out.println("Thoát chương trình.");
                default -> System.out.println("Chọn sai, vui lòng nhập 1-6.");
            }
        } while (choice != 6);
        InputHelper.closeScanner();
    }

    private static void printMenu() {
        System.out.println("\n========== QUẢN LÝ SÁCH THƯ VIỆN ==========");
        System.out.println("1. Thêm sách mới");
        System.out.println("2. Cập nhật thông tin sách");
        System.out.println("3. Xóa sách");
        System.out.println("4. Tìm kiếm sách theo tác giả");
        System.out.println("5. Hiển thị tất cả sách");
        System.out.println("6. Thoát");
    }

    // ---- 1. Thêm sách ----
    private static void addBook() {
        System.out.println("\n--- THÊM SÁCH MỚI ---");
        try {
            String title = InputHelper.readString("Tiêu đề: ", true);
            String author = InputHelper.readString("Tác giả: ", true);
            int year = InputHelper.readInt("Năm xuất bản (1000 - 2025): ", 1000, 2025);
            BigDecimal price = InputHelper.readBigDecimal("Giá sách: ");

            Book book = new Book(0, title, author, year, price);
            service.addBook(book);
            System.out.println("✓ Thêm sách thành công!");
        } catch (SQLException e) {
            System.out.println("Lỗi CSDL: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    // ---- 2. Cập nhật sách ----
    private static void updateBook() {
        System.out.println("\n--- CẬP NHẬT SÁCH ---");
        try {
            int id = InputHelper.readInt("Nhập ID sách cần cập nhật: ", 1, Integer.MAX_VALUE);

            // Lấy thông tin sách hiện tại
            Book existing = service.findById(id);
            if (existing == null) {
                System.out.println("Không tìm thấy sách có ID " + id);
                return;
            }

            System.out.println("Thông tin hiện tại: " + existing);
            System.out.println("(Bỏ trống để giữ nguyên giá trị cũ)");

            String title = InputHelper.readString("Tiêu đề mới: ", false);
            if (title.isEmpty()) title = existing.getTitle();

            String author = InputHelper.readString("Tác giả mới: ", false);
            if (author.isEmpty()) author = existing.getAuthor();

            int year = InputHelper.readInt("Năm xuất bản mới (1000 - 2025): ", 1000, 2025);

            String priceStr = "";
            BigDecimal price = null;
            while (true) {
                System.out.print("Giá mới: ");
                priceStr = InputHelper.readString("", false);
                if (priceStr.isEmpty()) {
                    price = existing.getPrice();
                    break;
                }
                try {
                    price = new BigDecimal(priceStr);
                    if (price.compareTo(BigDecimal.ZERO) >= 0) break;
                    System.out.println("Giá không được âm!");
                } catch (NumberFormatException e) {
                    System.out.println("Lỗi: Vui lòng nhập số hợp lệ!");
                }
            }

            Book updatedBook = new Book(id, title, author, year, price);
            service.updateBook(updatedBook);
            System.out.println("✓ Cập nhật sách thành công!");
        } catch (SQLException e) {
            System.out.println("Lỗi CSDL: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    // ---- 3. Xóa sách ----
    private static void deleteBook() {
        System.out.println("\n--- XÓA SÁCH ---");
        try {
            int id = InputHelper.readInt("Nhập ID sách cần xóa: ", 1, Integer.MAX_VALUE);
            service.deleteBook(id);
            System.out.println("✓ Xóa sách thành công!");
        } catch (SQLException e) {
            System.out.println("Lỗi CSDL: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    // ---- 4. Tìm theo tác giả ----
    private static void findBooksByAuthor() {
        System.out.println("\n--- TÌM SÁCH THEO TÁC GIẢ ---");
        try {
            String author = InputHelper.readString("Nhập tên tác giả (có thể nhập một phần): ", true);
            List<Book> books = service.findBooksByAuthor(author);
            if (books.isEmpty()) {
                System.out.println("Không tìm thấy sách nào của tác giả \"" + author + "\".");
            } else {
                System.out.println("Kết quả tìm thấy (" + books.size() + " cuốn):");
                for (Book b : books) {
                    System.out.println(b);
                }
            }
        } catch (SQLException e) {
            System.out.println("Lỗi CSDL: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    // ---- 5. Hiển thị tất cả ----
    private static void listAllBooks() {
        System.out.println("\n--- DANH SÁCH TẤT CẢ SÁCH ---");
        try {
            List<Book> books = service.listAllBooks();
            if (books.isEmpty()) {
                System.out.println("Thư viện chưa có sách nào.");
            } else {
                System.out.println("Tổng số sách: " + books.size());
                for (Book b : books) {
                    System.out.println(b);
                }
            }
        } catch (SQLException e) {
            System.out.println("Lỗi CSDL: " + e.getMessage());
        }
    }
}