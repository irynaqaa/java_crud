package net.guides.springboot2.springboot2jpacrudexample.service;

import net.guides.springboot2.springboot2jpacrudexample.entity.CustomerChange;
import net.guides.springboot2.springboot2jpacrudexample.repository.CustomerChangeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CustomerChangeService {

    private final CustomerChangeRepository customerChangeRepository;

    @Autowired
    public CustomerChangeService(CustomerChangeRepository customerChangeRepository) {
        this.customerChangeRepository = customerChangeRepository;
    }

    public List<CustomerChange> getCustomerChanges() {
        try {
            return customerChangeRepository.findCustomerChangesOrderByValidFrom();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<CustomerChange> updateCustomerChanges(LocalDateTime endOfTime, List<CustomerChange> customerChanges) {
        for (CustomerChange customerChange : customerChanges) {
            LocalDateTime nextValidFrom = getNextValidFrom(customerChange, endOfTime);
            customerChange.setValidTo(nextValidFrom);
            customerChangeRepository.save(customerChange);
        }
        return customerChanges;
    }

    public LocalDateTime getNextValidFrom(CustomerChange customerChange, LocalDateTime endOfTime) {
        LocalDateTime nextValidFrom = customerChangeRepository.findMinValidFrom(customerChange.getWwiCustomerId(), customerChange.getValidFrom());
        return nextValidFrom != null ? nextValidFrom : endOfTime;
    }
}