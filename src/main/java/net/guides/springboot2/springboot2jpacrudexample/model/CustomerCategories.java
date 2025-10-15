package net.guides.springboot2.springboot2jpacrudexample.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "Sales.CustomerCategories", schema = "dbo")
public class CustomerCategories {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer customerCategoryID;

    public CustomerCategories() {
    }

    public CustomerCategories(Integer customerCategoryID) {
        this.customerCategoryID = customerCategoryID;
    }

    public Integer getCustomerCategoryID() {
        return customerCategoryID;
    }

    public void setCustomerCategoryID(Integer customerCategoryID) {
        this.customerCategoryID = customerCategoryID;
    }
}