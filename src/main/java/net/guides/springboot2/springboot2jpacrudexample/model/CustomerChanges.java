package net.guides.springboot2.springboot2jpacrudexample.model;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "CustomerChanges")
public class CustomerChanges {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CustomerID")
    private Integer customerID;

    @Column(name = "BuyingGroupID", nullable = false)
    private Long buyingGroupID;

    @Column(name = "CustomerCategoryID", nullable = false)
    private Integer customerCategoryID;

    @Column(name = "BillToCustomerID", nullable = false)
    private Integer billToCustomerID;

    @Column(name = "PrimaryContactPersonID", nullable = false)
    private Integer primaryContactPersonID;

    @Column(name = "ValidFrom", nullable = false)
    private Date validFrom;

    public CustomerChanges() {
    }

    public CustomerChanges(Integer customerID, Long buyingGroupID, Integer customerCategoryID, Integer billToCustomerID, Integer primaryContactPersonID, Date validFrom) {
        this.customerID = customerID;
        this.buyingGroupID = buyingGroupID;
        this.customerCategoryID = customerCategoryID;
        this.billToCustomerID = billToCustomerID;
        this.primaryContactPersonID = primaryContactPersonID;
        this.validFrom = validFrom;
    }

    public Integer getCustomerID() {
        return customerID;
    }

    public void setCustomerID(Integer customerID) {
        this.customerID = customerID;
    }

    public Long getBuyingGroupID() {
        return buyingGroupID;
    }

    public void setBuyingGroupID(Long buyingGroupID) {
        this.buyingGroupID = buyingGroupID;
    }

    public Integer getCustomerCategoryID() {
        return customerCategoryID;
    }

    public void setCustomerCategoryID(Integer customerCategoryID) {
        this.customerCategoryID = customerCategoryID;
    }

    public Integer getBillToCustomerID() {
        return billToCustomerID;
    }

    public void setBillToCustomerID(Integer billToCustomerID) {
        this.billToCustomerID = billToCustomerID;
    }

    public Integer getPrimaryContactPersonID() {
        return primaryContactPersonID;
    }

    public void setPrimaryContactPersonID(Integer primaryContactPersonID) {
        this.primaryContactPersonID = primaryContactPersonID;
    }

    public Date getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(Date validFrom) {
        this.validFrom = validFrom;
    }
}