package net.guides.springboot2.springboot2jpacrudexample.repository;

import net.guides.springboot2.springboot2jpacrudexample.entity.BuyingGroups;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BuyingGroupsRepository extends JpaRepository<BuyingGroups, Long> {

    List<BuyingGroups> findAll();

    Optional<BuyingGroups> findById(Long id);

    BuyingGroups save(BuyingGroups buyingGroups);

    void deleteById(Long id);
}