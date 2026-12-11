package com.chetu.Employee_Mangement_System.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.chetu.Employee_Mangement_System.dto.ResponseStructure;
import com.chetu.Employee_Mangement_System.entity.Employee;
import com.chetu.Employee_Mangement_System.service.EmployeeService;

@RestController
public class EmployeeController {

	@Autowired
	EmployeeService service;

	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<Employee>> save(@RequestBody Employee e) {
		Employee emp = service.save(e);
		ResponseStructure<Employee> rs = new ResponseStructure<Employee>();
		rs.setMsg("Data Saved Successfully");
		rs.setData(emp);
		return new ResponseEntity<ResponseStructure<Employee>>(rs, HttpStatus.CREATED);
	}

	@GetMapping("/find")
	public List<Employee> find() {
		return service.findAll();
	}

	@GetMapping("/find/{id}")
	public Employee findById(@PathVariable int id) {
		return service.findById(id);
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<ResponseStructure<Employee>> update(@RequestBody Employee e, @PathVariable int id) {
		Employee emp = service.update(id, e);
		ResponseStructure<Employee> rs = new ResponseStructure<Employee>();
		rs.setData(emp);
		rs.setMsg("Employee with ID " + id + " updated successfully");
		rs.setStatus(HttpStatus.OK.value());
		return new ResponseEntity<ResponseStructure<Employee>>(rs, HttpStatus.OK);
	}

	@DeleteMapping("/delete")
	public ResponseEntity<ResponseStructure<Employee>> delete() {
		service.deleteAll();
		ResponseStructure<Employee> rs = new ResponseStructure<Employee>();
		rs.setMsg("All Your data got deleted");
		return new ResponseEntity<ResponseStructure<Employee>>(rs, HttpStatus.OK);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<ResponseStructure<Employee>> deleteById(@PathVariable int id) {
		service.deleteById(id);
		ResponseStructure<Employee> rs = new ResponseStructure<Employee>();
		rs.setMsg("Your Data at Id :" + id + " got deleted Successfully");
		return new ResponseEntity<ResponseStructure<Employee>>(rs, HttpStatus.OK);
	}
}
