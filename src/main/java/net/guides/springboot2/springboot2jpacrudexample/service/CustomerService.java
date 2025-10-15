package net.guides.springboot2.springboot2jpacrudexample.service;

import net.guides.springboot2.springboot2jpacrudexample.entity.Customer;
import net.guides.springboot2.springboot2jpacrudexample.repository.CustomerArchiveRepository;
import net.guides.springboot2.springboot2jpacrudexample.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class CustomerService {

    private final CustomerArchiveRepository customerArchiveRepository;
    private final CustomerRepository customerRepository;

    @Autowired
    public CustomerService(CustomerArchiveRepository customerArchiveRepository, CustomerRepository customerRepository) {
        this.customerArchiveRepository = customerArchiveRepository;
        this.customerRepository = customerRepository;
    }

    public List<Customer> getCustomersByValidFromBetween(LocalDateTime lastCutoff, LocalDateTime newCutoff) {
        Assert.notNull(lastCutoff, "lastCutoff must not be null");
        Assert.notNull(newCutoff, "newCutoff must not be null");
        try {
            List<Customer> customerArchives = customerArchiveRepository.findCustomerArchivesByValidFromBetween(lastCutoff, newCutoff);
            List<Customer> customers = customerRepository.findCustomersByValidFromBetween(lastCutoff, newCutoff);
            return Stream.concat(customerArchives.stream(), customers.stream())
                    .sorted((c1, c2) -> c1.getValidFrom().compareTo(c2.getValidFrom()))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException("Error retrieving customers", e);
        }
    }
}