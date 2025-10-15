package net.guides.springboot2.springboot2jpacrudexample.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class CustomerArchive {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer CustomerID;

    @Column(name = "ValidFrom")
    private LocalDateTime ValidFrom;

    public CustomerArchive() {
    }

    public CustomerArchive(Integer customerID, LocalDateTime validFrom) {
        CustomerID = customerID;
        ValidFrom = validFrom;
    }

    public Integer getCustomerID() {
        return CustomerID;
    }

    public void setCustomerID(Integer customerID) {
        CustomerID = customerID;
    }

    public LocalDateTime getValidFrom() {
        return ValidFrom;
    }

    public void setValidFrom(LocalDateTime validFrom) {
        ValidFrom = validFrom;
    }
}