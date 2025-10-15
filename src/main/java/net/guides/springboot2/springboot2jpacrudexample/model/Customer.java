package net.guides.springboot2.springboot2jpacrudexample.model;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Table(name = "Customer")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "CustomerID")
    private Integer customerID;

    @Column(name = "ValidFrom")
    private LocalDateTime validFrom;

    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "name")
    private String name;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "buyingGroup", nullable = false)
    private BuyingGroup buyingGroup;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "customerCategory", nullable = false)
    private CustomerCategory customerCategory;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "person", nullable = false)
    private Person person;

    public Customer() {
    }

    public Customer(Long id, Integer customerID, LocalDateTime validFrom, String name, BuyingGroup buyingGroup, CustomerCategory customerCategory, Person person) {
        this.id = id;
        this.customerID = customerID;
        this.validFrom = validFrom;
        this.name = name;
        this.buyingGroup = buyingGroup;
        this.customerCategory = customerCategory;
        this.person = person;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getCustomerID() {
        return customerID;
    }

    public void setCustomerID(Integer customerID) {
        this.customerID = customerID;
    }

    public LocalDateTime getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(LocalDateTime validFrom) {
        this.validFrom = validFrom;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BuyingGroup getBuyingGroup() {
        return buyingGroup;
    }

    public void setBuyingGroup(BuyingGroup buyingGroup) {
        this.buyingGroup = buyingGroup;
    }

    public CustomerCategory getCustomerCategory() {
        return customerCategory;
    }

    public void setCustomerCategory(CustomerCategory customerCategory) {
        this.customerCategory = customerCategory;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }
}