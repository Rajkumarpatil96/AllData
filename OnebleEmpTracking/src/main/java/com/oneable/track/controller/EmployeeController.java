package com.oneable.track.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.oneable.track.Service.iface.EmployeeServiceIface;
import com.oneable.track.entity.Employee;

@RestController
public class EmployeeController {
@Autowired
EmployeeServiceIface  employeeServiceIface;
@PostMapping("/newemp")
public Employee createEmployee(@RequestBody Employee emp)
{
	return employeeServiceIface.createEmployee(emp);
	
}
@PutMapping("/update/{id}")
public Employee updateEmployee(@RequestBody Employee employee,@PathVariable int id)
{
	return employeeServiceIface.updateEmployee(employee, id);
}
@GetMapping("/allEmployee")
public List<Employee> getallEmployee()
{
	return employeeServiceIface.getAllEmployee();
	
}
}
