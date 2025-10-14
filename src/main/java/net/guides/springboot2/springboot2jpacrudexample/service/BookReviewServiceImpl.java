package net.guides.springboot2.springboot2jpacrudexample.service;

import net.guides.springboot2.springboot2jpacrudexample.entity.BookReview;
import net.guides.springboot2.springboot2jpacrudexample.repository.BookReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class BookReviewServiceImpl {

    private final BookReviewRepository bookReviewRepository;

    @Autowired
    public BookReviewServiceImpl(BookReviewRepository bookReviewRepository) {
        this.bookReviewRepository = bookReviewRepository;
    }

    public void addBookReview(Integer bookId, Integer patronId, Integer rating, String reviewText) {
        if (bookId == null || patronId == null || rating == null || reviewText == null || reviewText.isEmpty()) {
            throw new RuntimeException("Invalid input parameters");
        }
        BookReview bookReview = new BookReview();
        bookReview.setBookId(bookId);
        bookReview.setPatronId(patronId);
        bookReview.setRating(rating);
        bookReview.setReviewText(reviewText);
        bookReview.setReviewDate(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        bookReview.setStatus("PENDING");
        bookReviewRepository.save(bookReview);
    }
}