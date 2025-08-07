package com.spring.demo.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.demo.repository.Employee;
import com.spring.demo.repository.EmployeeRepo;

import jakarta.websocket.server.PathParam;

@RestController
public class EmployeeController {
	
	@Autowired
	EmployeeRepo repo;
	
	@GetMapping("Employees")
	List<Employee>getEmployeeList(){
		
		List<Employee> empList = (List<Employee>) repo.findAll();
		return empList;
	}

	@GetMapping("Employee")
	Optional<Employee> getEmployee(@PathParam(value = "Id")  int id){
		
		Optional<Employee> emp = repo.findById(id);
		
		return emp;
	}
}
