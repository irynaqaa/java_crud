package net.guides.springboot2.springboot2jpacrudexample.service;

import net.guides.springboot2.springboot2jpacrudexample.model.BookReview;
import net.guides.springboot2.springboot2jpacrudexample.repository.BookReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookReviewService {

    private final BookReviewRepository bookReviewRepository;

    @Autowired
    public BookReviewService(BookReviewRepository bookReviewRepository) {
        this.bookReviewRepository = bookReviewRepository;
    }

    public BookReview addBookReview(BookReview bookReview) {
        bookReview.setReviewDate(LocalDateTime.now());
        bookReview.setStatus("PENDING");
        return bookReviewRepository.save(bookReview);
    }
}