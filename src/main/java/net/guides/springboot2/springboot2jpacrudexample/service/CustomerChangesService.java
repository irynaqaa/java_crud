package net.guides.springboot2.springboot2jpacrudexample.service;

import net.guides.springboot2.springboot2jpacrudexample.entity.CustomerChanges;
import net.guides.springboot2.springboot2jpacrudexample.repository.CustomerChangesRepository;
import net.guides.springboot2.springboot2jpacrudexample.repository.CustomersRepository;
import net.guides.springboot2.springboot2jpacrudexample.repository.BuyingGroupsRepository;
import net.guides.springboot2.springboot2jpacrudexample.repository.CustomerCategoriesRepository;
import net.guides.springboot2.springboot2jpacrudexample.repository.PeopleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CustomerChangesService {

    private final CustomerChangesRepository customerChangesRepository;
    private final CustomersRepository customersRepository;
    private final BuyingGroupsRepository buyingGroupsRepository;
    private final CustomerCategoriesRepository customerCategoriesRepository;
    private final PeopleRepository peopleRepository;

    @Autowired
    public CustomerChangesService(CustomerChangesRepository customerChangesRepository, 
                                  CustomersRepository customersRepository, 
                                  BuyingGroupsRepository buyingGroupsRepository, 
                                  CustomerCategoriesRepository customerCategoriesRepository, 
                                  PeopleRepository peopleRepository) {
        this.customerChangesRepository = customerChangesRepository;
        this.customersRepository = customersRepository;
        this.buyingGroupsRepository = buyingGroupsRepository;
        this.customerCategoriesRepository = customerCategoriesRepository;
        this.peopleRepository = peopleRepository;
    }

    @Transactional
    public void insertCustomerChanges(LocalDateTime validFrom, Long buyingGroupID) {
        if (buyingGroupID == null) {
            throw new IllegalArgumentException("Buying group ID cannot be null");
        }
        if (validFrom == null) {
            throw new IllegalArgumentException("Valid from date cannot be null");
        }

        List<CustomerChanges> customerChangesList = customerChangesRepository.findByBuyingGroupID(buyingGroupID);
        if (!customerChangesList.isEmpty()) {
            throw new IllegalArgumentException("Customer changes already exist for the given buying group ID");
        }

        CustomerChanges customerChanges = new CustomerChanges();
        customerChanges.setValidFrom(validFrom);
        customerChanges.setBuyingGroupID(buyingGroupID);

        customerChangesRepository.save(customerChanges);
    }
}