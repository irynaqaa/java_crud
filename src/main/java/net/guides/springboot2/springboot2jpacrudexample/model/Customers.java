package net.guides.springboot2.springboot2jpacrudexample.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

@Entity
@Table(name = "Sales.Customers")
public class Customers {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer CustomerID;

    @NotNull
    private Integer BuyingGroupID;

    @NotNull
    private Integer CustomerCategoryID;

    private Integer BillToCustomerID;

    private Integer PrimaryContactPersonID;

    public Customers() {}

    public Customers(Integer CustomerID, Integer BuyingGroupID, Integer CustomerCategoryID, Integer BillToCustomerID, Integer PrimaryContactPersonID) {
        this.CustomerID = CustomerID;
        this.BuyingGroupID = BuyingGroupID;
        this.CustomerCategoryID = CustomerCategoryID;
        this.BillToCustomerID = BillToCustomerID;
        this.PrimaryContactPersonID = PrimaryContactPersonID;
    }

    public Integer getCustomerID() {
        return CustomerID;
    }

    public void setCustomerID(Integer CustomerID) {
        this.CustomerID = CustomerID;
    }

    public Integer getBuyingGroupID() {
        return BuyingGroupID;
    }

    public void setBuyingGroupID(Integer BuyingGroupID) {
        this.BuyingGroupID = BuyingGroupID;
    }

    public Integer getCustomerCategoryID() {
        return CustomerCategoryID;
    }

    public void setCustomerCategoryID(Integer CustomerCategoryID) {
        this.CustomerCategoryID = CustomerCategoryID;
    }

    public Integer getBillToCustomerID() {
        return BillToCustomerID;
    }

    public void setBillToCustomerID(Integer BillToCustomerID) {
        this.BillToCustomerID = BillToCustomerID;
    }

    public Integer getPrimaryContactPersonID() {
        return PrimaryContactPersonID;
    }

    public void setPrimaryContactPersonID(Integer PrimaryContactPersonID) {
        this.PrimaryContactPersonID = PrimaryContactPersonID;
    }
}