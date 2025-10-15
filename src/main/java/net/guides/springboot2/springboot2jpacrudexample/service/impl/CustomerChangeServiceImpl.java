package net.guides.springboot2.springboot2jpacrudexample.service.impl;

import net.guides.springboot2.springboot2jpacrudexample.entity.CustomerChange;
import net.guides.springboot2.springboot2jpacrudexample.repository.CustomerChangeRepository;
import net.guides.springboot2.springboot2jpacrudexample.service.CustomerChangeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CustomerChangeServiceImpl implements CustomerChangeService {

    private final CustomerChangeRepository customerChangeRepository;

    @Autowired
    public CustomerChangeServiceImpl(CustomerChangeRepository customerChangeRepository) {
        this.customerChangeRepository = customerChangeRepository;
    }

    @Override
    public List<CustomerChange> updateCustomerChanges(LocalDateTime endOfTime, List<CustomerChange> customerChanges) {
        if (endOfTime == null || customerChanges == null || customerChanges.isEmpty()) {
            throw new IllegalArgumentException("Invalid input parameters");
        }
        for (CustomerChange customerChange : customerChanges) {
            LocalDateTime nextValidFrom = getNextValidFrom(customerChange);
            customerChange.setValidTo(nextValidFrom != null ? nextValidFrom : endOfTime);
        }
        return customerChanges;
    }

    @Override
    public LocalDateTime getNextValidFrom(CustomerChange customerChange) {
        if (customerChange == null) {
            throw new IllegalArgumentException("Invalid customer change");
        }
        return customerChangeRepository.findNextValidFrom(customerChange.getCustomerId(), customerChange.getValidFrom());
    }
}