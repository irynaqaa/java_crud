package net.guides.springboot2.springboot2jpacrudexample.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "book_reviews", uniqueConstraints = @UniqueConstraint(columnNames = {"book_id", "patron_id"}))
public class BookReview {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "book_id", nullable = false)
    @NotNull
    private Integer bookId;

    @Column(name = "patron_id", nullable = false)
    @NotNull
    private Integer patronId;

    @Column(nullable = false)
    @NotNull
    private Integer rating;

    @Column(columnDefinition = "TEXT", nullable = false)
    @NotNull
    private String reviewText;

    @Column(name = "review_date", nullable = false, updatable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime reviewDate;

    @Column(nullable = false, columnDefinition = "VARCHAR(255) DEFAULT 'PENDING'")
    private String status;

    public BookReview() {}

    public BookReview(Integer bookId, Integer patronId, Integer rating, String reviewText) {
        this.bookId = bookId;
        this.patronId = patronId;
        this.rating = rating;
        this.reviewText = reviewText;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getBookId() {
        return bookId;
    }

    public void setBookId(Integer bookId) {
        this.bookId = bookId;
    }

    public Integer getPatronId() {
        return patronId;
    }

    public void setPatronId(Integer patronId) {
        this.patronId = patronId;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public String getReviewText() {
        return reviewText;
    }

    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }

    public LocalDateTime getReviewDate() {
        return reviewDate;
    }

    public void setReviewDate(LocalDateTime reviewDate) {
        this.reviewDate = reviewDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}