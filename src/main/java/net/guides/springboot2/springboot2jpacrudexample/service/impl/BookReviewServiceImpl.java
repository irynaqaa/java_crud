package net.guides.springboot2.springboot2jpacrudexample.service.impl;

import net.guides.springboot2.springboot2jpacrudexample.repository.BookReviewRepository;
import net.guides.springboot2.springboot2jpacrudexample.service.BookReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Objects;

@Service
public class BookReviewServiceImpl implements BookReviewService {

    private final BookReviewRepository bookReviewRepository;

    @Autowired
    public BookReviewServiceImpl(BookReviewRepository bookReviewRepository) {
        this.bookReviewRepository = bookReviewRepository;
    }

    @Override
    public BookReview addBookReview(Long bookId, Long patronId, Integer rating, String reviewText) {
        if (Objects.isNull(bookId) || Objects.isNull(patronId) || Objects.isNull(rating) || Objects.isNull(reviewText)) {
            throw new IllegalArgumentException("Input parameters cannot be null");
        }
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }
        BookReview bookReview = new BookReview();
        bookReview.setBookId(bookId);
        bookReview.setPatronId(patronId);
        bookReview.setRating(rating);
        bookReview.setReviewText(reviewText);
        bookReview.setReviewDate(LocalDateTime.now());
        bookReview.setStatus("PENDING");
        return bookReviewRepository.save(bookReview);
    }
}