package net.guides.springboot2.springboot2jpacrudexample.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface BookReviewRepository extends JpaRepository<BookReview, Integer> {

    @Transactional
    BookReview save(BookReview bookReview);

    List<BookReview> findAll();

    @Query("SELECT br FROM BookReview br WHERE br.id = :id")
    BookReview findBookReviewById(@Param("id") Integer id);
}