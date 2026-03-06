package com.example.ProjectEmployee;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
	@Autowired
	private EmployeeRepository repository;
//	Create data
	public  Employee createEmployee(Employee employee) {
		return repository.save(employee);
	}
//	get data
	public List<Employee>getAllEmployees(){
		return repository.findAll();
	}
//	get single data
	public Optional<Employee>getEmployeeById(long id){
		return repository.findById(id);
	}
//	delete data
	public void deleteEmployee(long id) {
		repository.deleteById(id);
	}
//	update data
	public Employee updateEmployee(long id,Employee updateEmployee) {
		Employee employee= repository.findById(id).orElseThrow();
		employee.setName(updateEmployee.getName());
		employee.setEmail(updateEmployee.getEmail());
		employee.setDepartment(updateEmployee.getDepartment());
		employee.setSalary(updateEmployee.getSalary());
		return repository.save(employee);
			
		}
		
		
		
	}
	
	
	
	
	
	

