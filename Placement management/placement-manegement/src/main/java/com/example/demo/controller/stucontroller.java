package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.service.Studentservice;

@RestController
public class stucontroller {
	@Autowired
	public Studentservice ster;
	@PostMapping("/addemp")
	public Student regstudent(@RequestBody Student emp) {
		return ster.addstudent(emp);
	}

}
