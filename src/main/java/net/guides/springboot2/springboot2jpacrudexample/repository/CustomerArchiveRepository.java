package net.guides.springboot2.springboot2jpacrudexample.repository;

import net.guides.springboot2.springboot2jpacrudexample.entity.CustomerArchive;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Repository
@Transactional
public interface CustomerArchiveRepository extends JpaRepository<CustomerArchive, Long> {

    @Query("SELECT c FROM CustomerArchive c WHERE c.validFrom > :lastCutoff AND c.validFrom <= :newCutoff")
    List<CustomerArchive> findCustomerArchivesByValidFromBetween(@Param("lastCutoff") Date lastCutoff, @Param("newCutoff") Date newCutoff);
}