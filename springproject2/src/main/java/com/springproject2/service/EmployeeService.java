package com.springproject2.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springproject2.model.Employee;
import com.springproject2.repo.EmployeeRepo;

@Service
public class EmployeeService {
	@Autowired
	private EmployeeRepo employeeRepo;

	public Employee save(Employee emp) {
		// TODO Auto-generated method stub
		return employeeRepo.save(emp) ;
	}

	public Employee getById(int id) {
		// TODO Auto-generated method stub
		return employeeRepo.getById(id);
	}

	public Employee update(int id, Employee emp) {
		// TODO Auto-generated method stub
		
		Employee temp=employeeRepo.findById(id).orElse(null);
		temp.setName(emp.getName());
		temp.setSalary(emp.getSalary());
		return employeeRepo.save(temp);
	}

	public void delete(int id) {
		// TODO Auto-generated method stub
		Employee temp=employeeRepo.findById(id).orElse(null);
		
		
		employeeRepo.delete(temp);;
	}
	
	

}
