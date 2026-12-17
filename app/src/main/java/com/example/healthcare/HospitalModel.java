package com.example.healthcare;

public class HospitalModel {

    public String name;
    public String address;
    public double lat;
    public double lng;

    public HospitalModel(String name,String address,double lat,double lng){
        this.name=name;
        this.address=address;
        this.lat=lat;
        this.lng=lng;
    }
}