package com.kashmirdryfruits.entity;
import jakarta.persistence.*;
@Entity @Table(name="customers")
public class Customer { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @Column(nullable=false) private String name; @Column(nullable=false) private String phone; private String email;
 public Long getId(){return id;} public String getName(){return name;} public void setName(String n){name=n;} public String getPhone(){return phone;} public void setPhone(String p){phone=p;} public String getEmail(){return email;} public void setEmail(String e){email=e;} }
