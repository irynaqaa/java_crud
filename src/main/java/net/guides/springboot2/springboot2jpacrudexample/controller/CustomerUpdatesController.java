package net.guides.springboot2.springboot2jpacrudexample.controller;

import net.guides.springboot2.springboot2jpacrudexample.entity.Customer;
import net.guides.springboot2.springboot2jpacrudexample.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
public class CustomerUpdatesController {

    private final CustomerService customerService;

    @Autowired
    public CustomerUpdatesController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/customer-updates")
    public ResponseEntity<List<Customer>> getCustomerUpdates(@RequestParam("lastCutoff") String lastCutoff, @RequestParam("newCutoff") String newCutoff) {
        try {
            LocalDate lastCutoffDate = LocalDate.parse(lastCutoff);
            LocalDate newCutoffDate = LocalDate.parse(newCutoff);
            List<Customer> customerUpdates = customerService.getCustomersByValidFromBetween(lastCutoffDate, newCutoffDate);
            return new ResponseEntity<>(customerUpdates, HttpStatus.OK);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}