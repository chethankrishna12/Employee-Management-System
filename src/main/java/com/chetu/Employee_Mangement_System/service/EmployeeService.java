package com.chetu.Employee_Mangement_System.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chetu.Employee_Mangement_System.entity.Employee;
import com.chetu.Employee_Mangement_System.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	@Autowired
	EmployeeRepository repo;
	
	public Employee save(Employee e) {
		return repo.save(e);
	}
	
	public List<Employee> findAll() {
		return repo.findAll();
	}
	
	public Employee findById(int id) {
		Optional<Employee> byid=repo.findById(id);
		if(byid.isPresent()) {
			return byid.get();
		}
		return null;
		
		
	}

}
