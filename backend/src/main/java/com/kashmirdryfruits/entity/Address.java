package com.kashmirdryfruits.entity;
import jakarta.persistence.*;
@Entity @Table(name="addresses")
public class Address { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @Column(length=1000) private String line1; private String city; private String pinCode;
 public Long getId(){return id;} public String getLine1(){return line1;} public void setLine1(String s){line1=s;} public String getCity(){return city;} public void setCity(String s){city=s;} public String getPinCode(){return pinCode;} public void setPinCode(String s){pinCode=s;} }
