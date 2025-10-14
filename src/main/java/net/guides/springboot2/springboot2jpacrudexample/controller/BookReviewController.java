package net.guides.springboot2.springboot2jpacrudexample.controller;

import net.guides.springboot2.springboot2jpacrudexample.dto.BookReviewDto;
import net.guides.springboot2.springboot2jpacrudexample.entity.BookReview;
import net.guides.springboot2.springboot2jpacrudexample.service.BookReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/api")
public class BookReviewController {

    private final BookReviewService bookReviewService;

    @Autowired
    public BookReviewController(BookReviewService bookReviewService) {
        this.bookReviewService = bookReviewService;
    }

    @PostMapping("/book-reviews")
    public ResponseEntity<BookReview> addBookReview(@Valid @RequestBody BookReviewDto bookReviewDto) {
        if (bookReviewDto.getBookId() == null || bookReviewDto.getBookId().isEmpty() ||
                bookReviewDto.getPatronId() == null || bookReviewDto.getPatronId().isEmpty() ||
                bookReviewDto.getRating() == null || bookReviewDto.getRating().isEmpty() ||
                bookReviewDto.getReviewText() == null || bookReviewDto.getReviewText().isEmpty()) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        BookReview bookReview = new BookReview();
        bookReview.setBookId(bookReviewDto.getBookId());
        bookReview.setPatronId(bookReviewDto.getPatronId());
        bookReview.setRating(bookReviewDto.getRating());
        bookReview.setReviewText(bookReviewDto.getReviewText());

        try {
            BookReview createdBookReview = bookReviewService.addBookReview(bookReview);
            return new ResponseEntity<>(createdBookReview, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}