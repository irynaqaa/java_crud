package net.guides.springboot2.springboot2jpacrudexample.controller;

import net.guides.springboot2.springboot2jpacrudexample.dto.CustomerChangeRequest;
import net.guides.springboot2.springboot2jpacrudexample.dto.CustomerChangeResponse;
import net.guides.springboot2.springboot2jpacrudexample.service.CustomerChangeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

@RestController
@RequestMapping("/api")
public class CustomerChangeController {

    private final CustomerChangeService customerChangeService;

    @Autowired
    public CustomerChangeController(CustomerChangeService customerChangeService) {
        this.customerChangeService = customerChangeService;
    }

    @GetMapping("/customer-changes")
    public ResponseEntity<List<CustomerChangeResponse>> getCustomerChanges(@RequestParam(required = false) String startDate, @RequestParam(required = false) String endDate) {
        try {
            List<CustomerChangeResponse> customerChanges = customerChangeService.getCustomerChanges(startDate, endDate);
            return new ResponseEntity<>(customerChanges, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/update-customer-changes")
    public ResponseEntity<CustomerChangeResponse> updateCustomerChanges(@RequestBody CustomerChangeRequest customerChangeRequest) {
        try {
            if (customerChangeRequest == null || customerChangeRequest.getCustomerChanges() == null || customerChangeRequest.getCustomerChanges().isEmpty()) {
                return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
            }
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            try {
                LocalDate endOfTime = LocalDate.parse(customerChangeRequest.getEndOfTime(), formatter);
                List<CustomerChangeResponse> updatedCustomerChanges = customerChangeService.updateCustomerChanges(endOfTime, customerChangeRequest.getCustomerChanges());
                CustomerChangeResponse response = new CustomerChangeResponse();
                response.setStatus("success");
                response.setPayload(updatedCustomerChanges);
                return new ResponseEntity<>(response, HttpStatus.OK);
            } catch (DateTimeParseException e) {
                return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}