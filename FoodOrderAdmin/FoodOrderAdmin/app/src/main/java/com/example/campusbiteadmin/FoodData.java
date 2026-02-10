package com.example.campusbiteadmin;

public class FoodData {

    public String foodname, fooddescription, foodprice, foodcategory, foodimage, adminID, adminshopname, adminphoneno, adminname;

    public FoodData() {
    }


    public FoodData(String foodname, String fooddescription, String foodprice, String foodcategory, String foodimage, String adminID, String adminshopname, String adminphoneno, String adminname) {
        this.foodname = foodname;
        this.fooddescription = fooddescription;
        this.foodprice = foodprice;
        this.foodcategory = foodcategory;
        this.foodimage = foodimage;
        this.adminID = adminID;
        this.adminshopname = adminshopname;
        this.adminphoneno = adminphoneno;
        this.adminname = adminname;
    }

    public String getFoodname() {
        return foodname;
    }

    public void setFoodname(String foodname) {
        this.foodname = foodname;
    }

    public String getFooddescription() {
        return fooddescription;
    }

    public void setFooddescription(String fooddescription) {
        this.fooddescription = fooddescription;
    }

    public String getFoodprice() {
        return foodprice;
    }

    public void setFoodprice(String foodprice) {
        this.foodprice = foodprice;
    }

    public String getFoodcategory() {
        return foodcategory;
    }

    public void setFoodcategory(String foodcategory) {
        this.foodcategory = foodcategory;
    }

    public String getFoodimage() {
        return foodimage;
    }

    public void setFoodimage(String foodimage) {
        this.foodimage = foodimage;
    }

    public String getAdminID() {
        return adminID;
    }

    public void setAdminID(String adminID) {
        this.adminID = adminID;
    }

    public String getAdminshopname() {
        return adminshopname;
    }

    public void setAdminshopname(String adminshopname) {
        this.adminshopname = adminshopname;
    }

    public String getAdminphoneno() {
        return adminphoneno;
    }

    public void setAdminphoneno(String adminphoneno) {
        this.adminphoneno = adminphoneno;
    }

    public String getAdminname() {
        return adminname;
    }

    public void setAdminname(String adminname) {
        this.adminname = adminname;
    }
}
