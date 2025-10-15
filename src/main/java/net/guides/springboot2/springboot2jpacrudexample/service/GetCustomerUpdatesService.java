package net.guides.springboot2.springboot2jpacrudexample.service;

import net.guides.springboot2.springboot2jpacrudexample.entity.Customer;
import net.guides.springboot2.springboot2jpacrudexample.entity.CustomerUpdate;
import net.guides.springboot2.springboot2jpacrudexample.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class GetCustomerUpdatesService {

    private final CustomerRepository customerRepository;

    @Autowired
    public GetCustomerUpdatesService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Cacheable("customerUpdates")
    public List<CustomerUpdate> getCustomerUpdatesWithDateFilter(LocalDateTime lastCutoff, LocalDateTime newCutoff) {
        if (lastCutoff == null || newCutoff == null) {
            throw new IllegalArgumentException("Both lastCutoff and newCutoff must be provided");
        }
        if (lastCutoff.isAfter(newCutoff)) {
            throw new IllegalArgumentException("lastCutoff must be before newCutoff");
        }

        List<Customer> customers = customerRepository.findAll();
        List<CustomerUpdate> customerUpdates = new ArrayList<>();

        for (Customer customer : customers) {
            if (customer.getUpdatedDate() != null && customer.getUpdatedDate().isAfter(lastCutoff) && customer.getUpdatedDate().isBefore(newCutoff)) {
                CustomerUpdate customerUpdate = new CustomerUpdate();
                customerUpdate.setCustomerId(customer.getId());
                customerUpdate.setCustomerName(customer.getName());
                customerUpdate.setUpdatedDate(customer.getUpdatedDate());
                customerUpdates.add(customerUpdate);
            }
        }

        return customerUpdates;
    }
}