package net.guides.springboot2.springboot2jpacrudexample.controller;

import net.guides.springboot2.springboot2jpacrudexample.dto.BookReviewRequestDto;
import net.guides.springboot2.springboot2jpacrudexample.dto.BookReviewResponseDto;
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
    public ResponseEntity<BookReviewResponseDto> addBookReview(@Valid @RequestBody BookReviewRequestDto bookReviewRequest) {
        try {
            if (bookReviewRequest.getBookId() == null || bookReviewRequest.getPatronId() == null || bookReviewRequest.getRating() == null || bookReviewRequest.getReviewText() == null) {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
            if (bookReviewRequest.getRating() < 1 || bookReviewRequest.getRating() > 5) {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
            BookReviewResponseDto bookReviewResponse = bookReviewService.addBookReviewWithDefaultStatus(bookReviewRequest.getBookId(), bookReviewRequest.getPatronId(), bookReviewRequest.getRating(), bookReviewRequest.getReviewText());
            return new ResponseEntity<>(bookReviewResponse, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}