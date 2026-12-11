package com.chetu.Employee_Mangement_System.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponseStructure<T> {
	private Integer status;
	private T data;
	private String msg;
}
