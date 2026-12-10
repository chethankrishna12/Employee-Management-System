package com.chetu.Employee_Mangement_System.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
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
	
	@GetMapping("/find")
	public List<Employee> find(){
		return service.findAll();
	}
	
	@GetMapping("/find/{id}")
	public Employee findById(@PathVariable int id){
		return service.findById(id);
	}
	
	@PutMapping("/update/{id}")
	public Employee update(@RequestBody Employee e, @PathVariable int id) {
		return service.update(id, e);
	}
	
	@DeleteMapping("delete")
	public void delete() {
		service.deleteAll();
	}
	
	@DeleteMapping("delete/{id}")
	public void deleteById(@PathVariable int id) {
		service.deleteById(id);
	}
}
