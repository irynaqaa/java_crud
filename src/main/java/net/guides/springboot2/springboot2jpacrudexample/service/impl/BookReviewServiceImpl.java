package net.guides.springboot2.springboot2jpacrudexample.service.impl;

import net.guides.springboot2.springboot2jpacrudexample.model.BookReview;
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
    public BookReview addBookReviewWithDefaultStatus(int bookId, int patronId, int rating, String reviewText) {
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }
        if (Objects.isNull(reviewText) || reviewText.isEmpty()) {
            throw new IllegalArgumentException("Review text cannot be null or empty");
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