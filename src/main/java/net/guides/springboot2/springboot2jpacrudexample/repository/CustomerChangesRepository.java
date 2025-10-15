package net.guides.springboot2.springboot2jpacrudexample.repository;

import net.guides.springboot2.springboot2jpacrudexample.entity.CustomerChanges;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface CustomerChangesRepository extends JpaRepository<CustomerChanges, Integer> {

    @Transactional
    CustomerChanges save(CustomerChanges customerChanges);

    List<CustomerChanges> findAll();

    @Query("SELECT c FROM CustomerChanges c WHERE c.buyingGroupID = :buyingGroupID")
    List<CustomerChanges> findByBuyingGroupID(@Param("buyingGroupID") Integer buyingGroupID);
}