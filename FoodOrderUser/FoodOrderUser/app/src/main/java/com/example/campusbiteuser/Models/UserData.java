package com.example.campusbiteuser.Models;

public class UserData {

    private String name;
    private String email;
    private String mno;
    private String userKey;
    private String collegeName; // Added new field for College Name

    public UserData() {
    }

    public UserData(String name, String email, String mno, String userKey, String collegeName) {
        this.name = name;
        this.email = email;
        this.mno = mno;
        this.userKey = userKey;
        this.collegeName = collegeName;
    }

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

    public String getUserKey() {
        return userKey;
    }

    public void setUserKey(String userKey) {
        this.userKey = userKey;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }
}
