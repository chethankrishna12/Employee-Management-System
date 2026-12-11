package com.chetu.Employee_Mangement_System.DTO;

import lombok.Data;

@Data
public class ResponseStructure<T> {
	private int status;
	private T data;
	private String msg;
}
