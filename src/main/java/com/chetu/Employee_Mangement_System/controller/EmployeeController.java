package com.chetu.Employee_Mangement_System.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.chetu.Employee_Mangement_System.entity.Employee;
import com.chetu.Employee_Mangement_System.service.EmployeeService;

@RestController
public class EmployeeController {
	
	@Autowired
	EmployeeService service;
	
	@PostMapping("/save")
	public Employee save(@RequestBody Employee e) {
		return service.save(e);
	}

}
