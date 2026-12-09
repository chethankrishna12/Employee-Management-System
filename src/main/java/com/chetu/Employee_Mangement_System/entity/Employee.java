package com.chetu.Employee_Mangement_System.entity;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class Employee {
private int id;
private String name;
private String email;
private String mobile;
private int age;
private String depatment;
private String destinaton;
private BigDecimal salaray;
}
