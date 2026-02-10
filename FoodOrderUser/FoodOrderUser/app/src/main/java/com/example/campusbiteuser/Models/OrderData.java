package com.example.campusbiteuser.Models;

public class OrderData {

    public String foodname;
    public String foodcategory;
    public String foodprice;
    public String cname;
    public String cphone;
    public String caddress = "";
    private String ckey;
    private String aname;
    private String ashop;
    private String aphone;
    private String akey;
    private String orderkey;
    private String fimage;
    private String status;
    public String orderdate;
    public String fqt;
    public String fmembership;
    private String fdeliverymode;
    private String paymentMode, referenceId, qrCodeUrl; // New fields for Payment Mode

    public OrderData() {
    }

    public OrderData(String foodname, String foodcategory, String foodprice, String cname, String cphone, String caddress,
                     String ckey, String aname, String ashop, String aphone, String akey, String orderkey, String fimage,
                     String status, String orderdate, String fqt, String fmembership, String fdeliverymode,
                     String paymentMode, String referenceId, String qrCodeUrl) {
        this.foodname = foodname;
        this.foodcategory = foodcategory;
        this.foodprice = foodprice;
        this.cname = cname;
        this.cphone = cphone;
        this.caddress = caddress;
        this.ckey = ckey;
        this.aname = aname;
        this.ashop = ashop;
        this.aphone = aphone;
        this.akey = akey;
        this.orderkey = orderkey;
        this.fimage = fimage;
        this.status = status;
        this.orderdate = orderdate;
        this.fqt = fqt;
        this.fmembership = fmembership;
        this.fdeliverymode = fdeliverymode;
        this.paymentMode = paymentMode;
        this.referenceId = referenceId;
        this.qrCodeUrl = qrCodeUrl;
    }

    public String getFoodname() {
        return foodname;
    }

    public void setFoodname(String foodname) {
        this.foodname = foodname;
    }

    public String getFoodcategory() {
        return foodcategory;
    }

    public void setFoodcategory(String foodcategory) {
        this.foodcategory = foodcategory;
    }

    public String getFoodprice() {
        return foodprice;
    }

    public void setFoodprice(String foodprice) {
        this.foodprice = foodprice;
    }

    public String getCname() {
        return cname;
    }

    public void setCname(String cname) {
        this.cname = cname;
    }

    public String getCphone() {
        return cphone;
    }

    public void setCphone(String cphone) {
        this.cphone = cphone;
    }

    public String getCaddress() {
        return caddress;
    }

    public void setCaddress(String caddress) {
        this.caddress = caddress;
    }

    public String getCkey() {
        return ckey;
    }

    public void setCkey(String ckey) {
        this.ckey = ckey;
    }

    public String getAname() {
        return aname;
    }

    public void setAname(String aname) {
        this.aname = aname;
    }

    public String getAshop() {
        return ashop;
    }

    public void setAshop(String ashop) {
        this.ashop = ashop;
    }

    public String getAphone() {
        return aphone;
    }

    public void setAphone(String aphone) {
        this.aphone = aphone;
    }

    public String getAkey() {
        return akey;
    }

    public void setAkey(String akey) {
        this.akey = akey;
    }

    public String getOrderkey() {
        return orderkey;
    }

    public void setOrderkey(String orderkey) {
        this.orderkey = orderkey;
    }

    public String getFimage() {
        return fimage;
    }

    public void setFimage(String fimage) {
        this.fimage = fimage;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getOrderdate() {
        return orderdate;
    }

    public void setOrderdate(String orderdate) {
        this.orderdate = orderdate;
    }

    public String getFqt() {
        return fqt;
    }

    public void setFqt(String fqt) {
        this.fqt = fqt;
    }

    public String getFmembership() {
        return fmembership;
    }

    public void setFmembership(String fmembership) {
        this.fmembership = fmembership;
    }

    public String getFdeliverymode() {
        return fdeliverymode;
    }

    public void setFdeliverymode(String fdeliverymode) {
        this.fdeliverymode = fdeliverymode;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getReferenceId() {
        return referenceId;
    }

    public void setReferenceId(String referenceId) {
        this.referenceId = referenceId;
    }

    public String getQrCodeUrl() {
        return qrCodeUrl;
    }

    public void setQrCodeUrl(String qrCodeUrl) {
        this.qrCodeUrl = qrCodeUrl;
    }
}
