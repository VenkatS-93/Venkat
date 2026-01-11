package com.honeywell.core.java;

public class productinfo {
    public String name;
    public double value;
    public  productinfo(String name, double value){
        this.name=name;
        this.value=value;
    }
    public String getname(){
        return name;
    }
    public double getvalue(){
        return value;
    }

}
