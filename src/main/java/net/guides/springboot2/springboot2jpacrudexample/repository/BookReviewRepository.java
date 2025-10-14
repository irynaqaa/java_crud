package net.guides.springboot2.springboot2jpacrudexample.repository;

import net.guides.springboot2.springboot2jpacrudexample.model.BookReview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Repository
public interface BookReviewRepository extends JpaRepository<BookReview, Long> {

    @Transactional
    BookReview save(BookReview bookReview);

    @Transactional
    List<BookReview> findAll();
}