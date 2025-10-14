package net.guides.springboot2.springboot2jpacrudexample.service;

import net.guides.springboot2.springboot2jpacrudexample.entity.BookReview;
import net.guides.springboot2.springboot2jpacrudexample.repository.BookReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class BookReviewServiceImpl {

    private final BookReviewRepository bookReviewRepository;

    @Autowired
    public BookReviewServiceImpl(BookReviewRepository bookReviewRepository) {
        this.bookReviewRepository = bookReviewRepository;
    }

    public BookReview addBookReview(Long bookId, Long patronId, Integer rating, String reviewText) {
        if (bookId == null || patronId == null || rating == null || reviewText == null || reviewText.isEmpty()) {
            throw new IllegalArgumentException("Invalid input parameters");
        }
        BookReview bookReview = new BookReview();
        bookReview.setBookId(bookId);
        bookReview.setPatronId(patronId);
        bookReview.setRating(rating);
        bookReview.setReviewText(reviewText);
        bookReview.setReviewDate(LocalDateTime.now());
        bookReview.setStatus("PENDING");
        try {
            return bookReviewRepository.save(bookReview);
        } catch (Exception e) {
            throw new RuntimeException("Error saving book review", e);
        }
    }
}