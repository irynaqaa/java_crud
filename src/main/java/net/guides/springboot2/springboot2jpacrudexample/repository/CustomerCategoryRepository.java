package net.guides.springboot2.springboot2jpacrudexample.repository;

import net.guides.springboot2.springboot2jpacrudexample.entity.CustomerCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerCategoryRepository extends JpaRepository<CustomerCategory, Long> {

    @Query("SELECT cc FROM CustomerCategory cc WHERE cc.name = :name")
    Optional<CustomerCategory> findCustomerCategoryByName(String name);
}