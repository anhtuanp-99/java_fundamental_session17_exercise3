package main.java.com.library.entity;

import java.math.BigDecimal;

/**
 * Entity Book – đại diện cho bảng books.
 * Mỗi đối tượng Book tương ứng với một dòng trong CSDL.
 */
public class Book {
    private int id;
    private String title;
    private String author;
    private int publishedYear;
    private BigDecimal price;

    public Book() {}

    public Book(int id, String title, String author, int publishedYear, BigDecimal price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publishedYear = publishedYear;
        this.price = price;
    }

    // ---- Getter và Setter (tính đóng gói) ----
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getPublishedYear() { return publishedYear; }
    public void setPublishedYear(int publishedYear) { this.publishedYear = publishedYear; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    /**
     * Ghi đè toString() để in thông tin sách đẹp hơn.
     */
    @Override
    public String toString() {
        return String.format("ID: %d | Tiêu đề: %s | Tác giả: %s | Năm: %d | Giá: %.2f",
                id, title, author, publishedYear, price);
    }
}