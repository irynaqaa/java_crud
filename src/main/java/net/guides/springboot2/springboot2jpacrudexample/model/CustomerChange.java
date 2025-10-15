package net.guides.springboot2.springboot2jpacrudexample.model;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Entity
@Table(name = "customer_change", uniqueConstraints = @UniqueConstraint(columnNames = "id"))
public class CustomerChange {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @NotNull
    private Long id;

    @Column(name = "wwi_customer_id")
    @NotNull
    private Long wwiCustomerId;

    @Column(name = "customer")
    private String customer;

    @Column(name = "bill_to_customer")
    private String billToCustomer;

    @Column(name = "category")
    private String category;

    @Column(name = "buying_group")
    private String buyingGroup;

    @Column(name = "primary_contact")
    private String primaryContact;

    @Column(name = "postal_code")
    private String postalCode;

    @Column(name = "valid_from")
    @NotNull
    private LocalDate validFrom;

    @Column(name = "valid_to")
    @NotNull
    private LocalDate validTo;

    public CustomerChange() {
    }

    public CustomerChange(Long id, Long wwiCustomerId, String customer, String billToCustomer, String category, String buyingGroup, String primaryContact, String postalCode, LocalDate validFrom, LocalDate validTo) {
        this.id = id;
        this.wwiCustomerId = wwiCustomerId;
        this.customer = customer;
        this.billToCustomer = billToCustomer;
        this.category = category;
        this.buyingGroup = buyingGroup;
        this.primaryContact = primaryContact;
        this.postalCode = postalCode;
        this.validFrom = validFrom;
        this.validTo = validTo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getWwiCustomerId() {
        return wwiCustomerId;
    }

    public void setWwiCustomerId(Long wwiCustomerId) {
        this.wwiCustomerId = wwiCustomerId;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public String getBillToCustomer() {
        return billToCustomer;
    }

    public void setBillToCustomer(String billToCustomer) {
        this.billToCustomer = billToCustomer;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getBuyingGroup() {
        return buyingGroup;
    }

    public void setBuyingGroup(String buyingGroup) {
        this.buyingGroup = buyingGroup;
    }

    public String getPrimaryContact() {
        return primaryContact;
    }

    public void setPrimaryContact(String primaryContact) {
        this.primaryContact = primaryContact;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public LocalDate getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(LocalDate validFrom) {
        this.validFrom = validFrom;
    }

    public LocalDate getValidTo() {
        return validTo;
    }

    public void setValidTo(LocalDate validTo) {
        this.validTo = validTo;
    }
}