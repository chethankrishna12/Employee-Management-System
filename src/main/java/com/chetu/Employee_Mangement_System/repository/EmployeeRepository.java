package com.chetu.Employee_Mangement_System.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chetu.Employee_Mangement_System.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	

}
