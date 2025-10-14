package net.guides.springboot2.springboot2jpacrudexample.service;

import net.guides.springboot2.springboot2jpacrudexample.entity.BookReview;
import net.guides.springboot2.springboot2jpacrudexample.repository.BookReviewRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class BookReviewService {

    private final BookReviewRepository bookReviewRepository;

    public BookReviewService(BookReviewRepository bookReviewRepository) {
        this.bookReviewRepository = bookReviewRepository;
    }

    public BookReview addBookReview(Long bookId, Long patronId, Integer rating, String reviewText) {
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