package net.guides.springboot2.springboot2jpacrudexample.repository;

import net.guides.springboot2.springboot2jpacrudexample.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    @Query("SELECT c FROM Customer c JOIN c.buyingGroup bg WHERE bg.id = :buyingGroupId")
    List<Customer> findCustomersByBuyingGroupID(@Param("buyingGroupId") Long buyingGroupId);

    @Query("SELECT c FROM Customer c WHERE c.validFrom BETWEEN :lastCutoff AND :newCutoff")
    List<Customer> findCustomersByValidFromBetween(@Param("lastCutoff") LocalDateTime lastCutoff, @Param("newCutoff") LocalDateTime newCutoff);
}