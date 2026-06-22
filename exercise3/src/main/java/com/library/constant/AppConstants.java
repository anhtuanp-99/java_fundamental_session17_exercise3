package main.java.com.library.constant;

/**
 * Lớp chứa hằng số kết nối CSDL.
 * static final: biến thuộc class, giá trị không đổi.
 */
public class AppConstants {
    public static final String DB_URL = "jdbc:postgresql://localhost:5432/library_db";
    public static final String DB_USER = "postgres";
    public static final String DB_PASSWORD = "anhtuansql"; // ← sửa theo máy bạn
}