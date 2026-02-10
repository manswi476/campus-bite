package com.example.campusbiteadmin.Models;

public class AdminData {

    private String name;
    private String email;
    private String mno;
    private String collegeName;
    private String restaurantName;
    private String restaurantAddress;
    private String adminKey;

    // Default constructor (Required for Firebase)
    public AdminData() {
    }

    // Parameterized Constructor
    public AdminData(String name, String email, String mno, String collegeName, String restaurantName, String restaurantAddress, String adminKey) {
        this.name = name;
        this.email = email;
        this.mno = mno;
        this.collegeName = collegeName;
        this.restaurantName = restaurantName;
        this.restaurantAddress = restaurantAddress;
        this.adminKey = adminKey;
    }

    // Getter and Setter Methods

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMno() {
        return mno;
    }

    public void setMno(String mno) {
        this.mno = mno;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    public String getRestaurantAddress() {
        return restaurantAddress;
    }

    public void setRestaurantAddress(String restaurantAddress) {
        this.restaurantAddress = restaurantAddress;
    }

    public String getAdminKey() {
        return adminKey;
    }

    public void setAdminKey(String adminKey) {
        this.adminKey = adminKey;
    }
}
