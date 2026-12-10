package com.chetu.Employee_Mangement_System.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.chetu.Employee_Mangement_System.entity.Employee;
import com.chetu.Employee_Mangement_System.service.EmployeeService;

@Controller
public class EmployeeController {
	
	@Autowired
	EmployeeService service;
	
	@GetMapping
	public Employee save(@RequestBody Employee e) {
		return service.save(e);
	}

}
