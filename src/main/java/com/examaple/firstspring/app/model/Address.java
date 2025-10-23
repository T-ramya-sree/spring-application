package com.examaple.firstspring.app.model;

public class Address {
    public int doorNo;
    public String streetname;

    @Override
    public String toString() {
        return "Address{" +
                "doorNo=" + doorNo +
                ", streetname='" + streetname + '\'' +
                '}';
    }
}
