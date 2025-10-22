package com.appdev.wildcatsfinder.pading3.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "lost_items")
public class LostEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "l_itemID")
    private Long l_itemID;

    @Column(name = "l_itemTitle")
    private String l_itemTitle;

    @Column(name = "l_itemDescription")
    private String l_itemDescription;

    @Column(name = "l_itemLocation")
    private String l_itemLocation;

    @Column(name = "l_itemDate")
    private String l_itemDate;

    // Getters and Setters
    public Long getL_itemID() {
        return l_itemID;
    }

    public void setL_itemID(Long l_itemID) {
        this.l_itemID = l_itemID;
    }

    public String getL_itemTitle() {
        return l_itemTitle;
    }

    public void setL_itemTitle(String l_itemTitle) {
        this.l_itemTitle = l_itemTitle;
    }

    public String getL_itemDescription() {
        return l_itemDescription;
    }

    public void setL_itemDescription(String l_itemDescription) {
        this.l_itemDescription = l_itemDescription;
    }

    public String getL_itemLocation() {
        return l_itemLocation;
    }

    public void setL_itemLocation(String l_itemLocation) {
        this.l_itemLocation = l_itemLocation;
    }

    public String getL_itemDate() {
        return l_itemDate;
    }

    public void setL_itemDate(String l_itemDate) {
        this.l_itemDate = l_itemDate;
    }
}
