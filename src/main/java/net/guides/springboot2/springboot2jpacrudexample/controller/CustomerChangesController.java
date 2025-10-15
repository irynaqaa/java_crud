package net.guides.springboot2.springboot2jpacrudexample.controller;

import net.guides.springboot2.springboot2jpacrudexample.dto.CustomerChangesRequest;
import net.guides.springboot2.springboot2jpacrudexample.dto.CustomerChangesResponse;
import net.guides.springboot2.springboot2jpacrudexample.service.CustomerChangesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
public class CustomerChangesController {

    private final CustomerChangesService customerChangesService;

    @Autowired
    public CustomerChangesController(CustomerChangesService customerChangesService) {
        this.customerChangesService = customerChangesService;
    }

    @PostMapping("/insert-customer-changes")
    public ResponseEntity<CustomerChangesResponse> insertCustomerChanges(@Valid @RequestBody CustomerChangesRequest request) {
        try {
            if (request.getValidFrom() == null || request.getBuyingGroupID() == null) {
                return ResponseEntity.badRequest().body(new CustomerChangesResponse("Error: validFrom and buyingGroupID cannot be null"));
            }
            CustomerChangesResponse response = customerChangesService.insertCustomerChanges(request.getValidFrom(), request.getBuyingGroupID());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomerChangesResponse("Error: " + e.getMessage()));
        }
    }
}