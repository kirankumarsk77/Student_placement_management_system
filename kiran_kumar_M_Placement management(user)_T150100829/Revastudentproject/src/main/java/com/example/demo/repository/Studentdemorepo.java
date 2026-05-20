package com.example.demo.repository;

import org.springframework.data.repository.CrudRepository;
import com.example.demo.entity.Studentdemo;

public interface Studentdemorepo extends CrudRepository<Studentdemo, Integer> {
}