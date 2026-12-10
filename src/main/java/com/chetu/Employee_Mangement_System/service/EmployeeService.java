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
		Optional<Employee> byid = repo.findById(id);
		if (byid.isPresent()) {
			return byid.get();
		}
		throw new RuntimeException("Employee not found");
	}

	public Employee update(int id, Employee employee) {
		Optional<Employee> e = repo.findById(id);

		if (e.isPresent()) {
			Employee emp = e.get();

			emp.setName(employee.getName());
			emp.setEmail(employee.getEmail());
			emp.setMobile(employee.getMobile());
			emp.setAge(employee.getAge());
			emp.setDestinaton(employee.getDestinaton());
			emp.setDepatment(employee.getDepatment());
			emp.setSalaray(employee.getSalaray());

			return repo.save(emp);
		}
		throw new RuntimeException("Employee Not Found");
	}

	public void deleteAll() {
		repo.deleteAll();
	}

	public void deleteById(int id) {
		Optional<Employee> byid = repo.findById(id);
		if (byid.isPresent()) {
			repo.deleteById(id);
		} else {
			throw new RuntimeException("Employee not found");
		}
	}

}
