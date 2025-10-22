package com.appdev.wildcatsfinder.pading3.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "found_items")
public class FoundEntity {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    @Column(name = "f_itemID")
    private Long f_itemID;

    @Column(name = "f_itemTitle")
    private String f_itemTitle;

    @Column(name = "f_itemDescription")
    private String f_itemDescription;

    @Column(name = "f_itemLocation")
    private String f_itemLocation;

    @Column(name = "f_itemDate")
    private String f_itemDate;

    // Getters and Setters
    public Long getF_itemID() {
        return f_itemID;
    }

    public void setF_itemID(Long f_itemID) {
        this.f_itemID = f_itemID;
    }

    public String getF_itemTitle() {
        return f_itemTitle;
    }

    public void setF_itemTitle(String f_itemTitle) {
        this.f_itemTitle = f_itemTitle;
    }

    public String getF_itemDescription() {
        return f_itemDescription;
    }

    public void setF_itemDescription(String f_itemDescription) {
        this.f_itemDescription = f_itemDescription;
    }

    public String getF_itemLocation() {
        return f_itemLocation;
    }

    public void setF_itemLocation(String f_itemLocation) {
        this.f_itemLocation = f_itemLocation;
    }

    public String getF_itemDate() {
        return f_itemDate;
    }

    public void setF_itemDate(String f_itemDate) {
        this.f_itemDate = f_itemDate;
    }
}
