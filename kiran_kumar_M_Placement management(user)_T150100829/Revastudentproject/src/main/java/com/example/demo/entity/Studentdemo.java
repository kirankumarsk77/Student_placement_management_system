package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Studentdemo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer rollno;

    private String name;
    private String address;

    public Integer getRollno() { return rollno; }
    public void setRollno(Integer rollno) { this.rollno = rollno; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}