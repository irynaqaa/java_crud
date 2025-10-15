package net.guides.springboot2.springboot2jpacrudexample.service;

import net.guides.springboot2.springboot2jpacrudexample.model.BookReview;
import net.guides.springboot2.springboot2jpacrudexample.repository.BookRepository;
import net.guides.springboot2.springboot2jpacrudexample.repository.BookReviewRepository;
import net.guides.springboot2.springboot2jpacrudexample.repository.PatronRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class BookReviewService {

    private final BookReviewRepository bookReviewRepository;
    private final BookRepository bookRepository;
    private final PatronRepository patronRepository;

    @Autowired
    public BookReviewService(BookReviewRepository bookReviewRepository, BookRepository bookRepository, PatronRepository patronRepository) {
        this.bookReviewRepository = bookReviewRepository;
        this.bookRepository = bookRepository;
        this.patronRepository = patronRepository;
    }

    public BookReview addBookReview(BookReview bookReview) {
        return bookReviewRepository.save(bookReview);
    }

    public BookReview addBookReview(Long bookId, Long patronId, Integer rating, String reviewText) {
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }
        if (reviewText == null || reviewText.isEmpty()) {
            throw new IllegalArgumentException("Review text is required");
        }

        Optional<Book> book = bookRepository.findById(bookId);
        if (book.isEmpty()) {
            throw new IllegalArgumentException("Book not found");
        }

        Optional<Patron> patron = patronRepository.findById(patronId);
        if (patron.isEmpty()) {
            throw new IllegalArgumentException("Patron not found");
        }

        BookReview bookReview = new BookReview();
        bookReview.setBook(book.get());
        bookReview.setPatron(patron.get());
        bookReview.setRating(rating);
        bookReview.setReviewText(reviewText);
        bookReview.setReviewDate(LocalDateTime.now());
        bookReview.setStatus("PENDING");

        return bookReviewRepository.save(bookReview);
    }
}