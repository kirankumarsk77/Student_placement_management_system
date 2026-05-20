package com.example.demo.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.entity.Studentdemo;
import com.example.demo.repository.Studentdemorepo;

@Service
public class Studentdemoservice {

    @Autowired
    private Studentdemorepo sr;

    public Studentdemo registerstudent(Studentdemo s) {
        return sr.save(s);
    }

    public List<Studentdemo> getStudents(){
        return (List<Studentdemo>) sr.findAll();
    }

    public void deletestudent(Integer id) {
        sr.deleteById(id);
    }
}