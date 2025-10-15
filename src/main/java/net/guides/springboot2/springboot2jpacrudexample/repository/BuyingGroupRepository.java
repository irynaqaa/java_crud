package net.guides.springboot2.springboot2jpacrudexample.repository;

import net.guides.springboot2.springboot2jpacrudexample.model.BuyingGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BuyingGroupRepository extends JpaRepository<BuyingGroup, Long> {
    @Query("SELECT bg FROM BuyingGroup bg WHERE bg.name = :name")
    BuyingGroup findBuyingGroupByName(@Param("name") String name);
}