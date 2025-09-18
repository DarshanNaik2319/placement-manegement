package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repository.Sturepository;
@Service
public class Studentservice {

@Autowired
public  Sturepository sturepo;
public Student addstudent(Student emp) {
	return sturepo.save(emp);
}
}
