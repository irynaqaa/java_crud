package net.guides.springboot2.springboot2jpacrudexample.service;

import net.guides.springboot2.springboot2jpacrudexample.model.BookReview;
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

    public BookReview addBookReview(BookReview bookReview) {
        if (bookReview == null) {
            throw new IllegalArgumentException("Book review is required");
        }
        if (bookReview.getBookId() == null || bookReview.getPatronId() == null || bookReview.getRating() == null || bookReview.getReviewText() == null) {
            throw new IllegalArgumentException("All fields are required");
        }
        bookReview.setReviewDate(LocalDateTime.now());
        bookReview.setStatus("PENDING");
        return bookReviewRepository.save(bookReview);
    }
}