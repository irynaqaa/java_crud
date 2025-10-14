package net.guides.springboot2.springboot2jpacrudexample.controller;

import net.guides.springboot2.springboot2jpacrudexample.model.BookReview;
import net.guides.springboot2.springboot2jpacrudexample.service.BookReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api")
public class BookReviewController {

    private final BookReviewService bookReviewService;

    @Autowired
    public BookReviewController(BookReviewService bookReviewService) {
        this.bookReviewService = bookReviewService;
    }

    @PostMapping("/book-reviews")
    public ResponseEntity<BookReview> addBookReview(@RequestParam Long bookId, @RequestParam Long patronId, @RequestParam Integer rating, @RequestParam String reviewText) {
        if (bookId == null || patronId == null || rating == null || reviewText == null || reviewText.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        try {
            BookReview bookReview = new BookReview();
            bookReview.setBookId(bookId);
            bookReview.setPatronId(patronId);
            bookReview.setRating(rating);
            bookReview.setReviewText(reviewText);
            bookReview.setReviewDate(LocalDateTime.now());
            bookReview.setStatus("PENDING");
            BookReview newBookReview = bookReviewService.addBookReview(bookReview);
            return new ResponseEntity<>(newBookReview, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}