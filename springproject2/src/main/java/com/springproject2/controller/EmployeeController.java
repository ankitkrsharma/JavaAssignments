package com.springproject2.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springproject2.model.Employee;
import com.springproject2.service.EmployeeService;

@RestController
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	@PostMapping("/add")
	public Employee save( @RequestBody Employee emp)
	{
		return employeeService.save(emp);
	}
	@GetMapping("/get/{id}")
	public Employee getByID(@PathVariable int id){
		return employeeService.getById(id);
		
	}
	@PutMapping("/put/{id}")
	public Employee updateData(@PathVariable int id , @RequestBody Employee emp) {
		return employeeService.update(id,emp);
	}
	
	@DeleteMapping("/delete/{id}")
	public void deleteData(@PathVariable int id) {
		employeeService.delete(id);
	}
	
	
	
}
