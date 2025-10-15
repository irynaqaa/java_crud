package net.guides.springboot2.springboot2jpacrudexample.controller;

import net.guides.springboot2.springboot2jpacrudexample.dto.CustomerUpdateResponse;
import net.guides.springboot2.springboot2jpacrudexample.service.GetCustomerUpdatesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

@RestController
public class GetCustomerUpdatesController {

    private final GetCustomerUpdatesService getCustomerUpdatesService;

    @Autowired
    public GetCustomerUpdatesController(GetCustomerUpdatesService getCustomerUpdatesService) {
        this.getCustomerUpdatesService = getCustomerUpdatesService;
    }

    @GetMapping("/customer/updates/{lastCutoff}/{newCutoff}")
    public ResponseEntity<List<CustomerUpdateResponse>> getCustomerUpdates(@PathVariable String lastCutoff, @PathVariable String newCutoff) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime lastCutoffDateTime = LocalDateTime.parse(lastCutoff, formatter);
            LocalDateTime newCutoffDateTime = LocalDateTime.parse(newCutoff, formatter);
            List<CustomerUpdateResponse> customerUpdates = getCustomerUpdatesService.getCustomerUpdatesWithDateFilter(lastCutoffDateTime, newCutoffDateTime);
            return new ResponseEntity<>(customerUpdates, HttpStatus.OK);
        } catch (DateTimeParseException e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/get-customer-updates")
    public ResponseEntity<CustomerUpdateResponse> getCustomerUpdates(@RequestParam String lastCutoff, @RequestParam String newCutoff) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime lastCutoffDateTime = LocalDateTime.parse(lastCutoff, formatter);
            LocalDateTime newCutoffDateTime = LocalDateTime.parse(newCutoff, formatter);
            List<CustomerUpdateResponse> customerUpdates = getCustomerUpdatesService.getCustomerUpdatesWithDateFilter(lastCutoffDateTime, newCutoffDateTime);
            CustomerUpdateResponse response = new CustomerUpdateResponse();
            response.setStatus("success");
            response.setPayload(customerUpdates);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (DateTimeParseException e) {
            CustomerUpdateResponse response = new CustomerUpdateResponse();
            response.setStatus("error");
            response.setPayload("Invalid date format");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            CustomerUpdateResponse response = new CustomerUpdateResponse();
            response.setStatus("error");
            response.setPayload("Internal server error");
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}