package net.guides.springboot2.springboot2jpacrudexample.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class BuyingGroups {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer buyingGroupID;

    public BuyingGroups() {
    }

    public BuyingGroups(Integer buyingGroupID) {
        this.buyingGroupID = buyingGroupID;
    }

    public Integer getBuyingGroupID() {
        return buyingGroupID;
    }

    public void setBuyingGroupID(Integer buyingGroupID) {
        this.buyingGroupID = buyingGroupID;
    }
}