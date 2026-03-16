package com.honeywell.core.java;

public class contentdetails {
    private String name;
    private double price;
    public contentdetails(String productname, double price){
        this.name=productname;
        this.price=price;

    }
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
}
