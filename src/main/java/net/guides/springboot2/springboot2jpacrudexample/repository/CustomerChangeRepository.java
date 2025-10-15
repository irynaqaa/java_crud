package net.guides.springboot2.springboot2jpacrudexample.repository;

import net.guides.springboot2.springboot2jpacrudexample.entity.CustomerChange;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface CustomerChangeRepository extends JpaRepository<CustomerChange, Long> {

    @Query(value = "SELECT * FROM CustomerChange ORDER BY ValidFrom", nativeQuery = true)
    List<CustomerChange> findCustomerChangesOrderByValidFrom();

    @Query(value = "SELECT * FROM CustomerChange WHERE ValidFrom = :validFrom ORDER BY ValidFrom", nativeQuery = true)
    List<CustomerChange> getCustomerChanges(@Param("validFrom") LocalDate validFrom);

    @Query(value = "SELECT MIN(c2.ValidFrom) FROM CustomerChange c1 INNER JOIN CustomerChange c2 ON c1.WWICustomerID = c2.WWICustomerID WHERE c1.WWICustomerID = :wwiCustomerId AND c1.ValidFrom = :validFrom AND c2.ValidFrom > :validFrom", nativeQuery = true)
    LocalDate findNextValidFrom(@Param("wwiCustomerId") Long wwiCustomerId, @Param("validFrom") LocalDate validFrom);
}