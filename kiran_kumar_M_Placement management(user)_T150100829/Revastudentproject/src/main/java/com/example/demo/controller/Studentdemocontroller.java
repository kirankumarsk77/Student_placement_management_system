package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Studentdemo;
import com.example.demo.service.Studentdemoservice;

@RestController
public class Studentdemocontroller {

    @Autowired
    private Studentdemoservice ss;

    @PostMapping("/addstudents")
    public Studentdemo registerstudent(@RequestBody Studentdemo s) {
        return ss.registerstudent(s);
    }

    @GetMapping("/students")
    public List<Studentdemo> getStudents(){
        return ss.getStudents();
    }

    @DeleteMapping("/deletestudents/{rollno}")
    public void deletestudent(@PathVariable Integer rollno) {
        ss.deletestudent(rollno);
    }
}