package com.oneable.track.Service.Impl;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.oneable.track.Repository.EmployeeRepo;
import com.oneable.track.Service.iface.EmployeeServiceIface;
import com.oneable.track.entity.Employee;
@Service
public class EmployeeService implements EmployeeServiceIface{
@Autowired
EmployeeRepo employeeRepo;
List<LocalDateTime>d1=new ArrayList<LocalDateTime>();

@Override
public Employee createEmployee(Employee employee) {
	LocalDateTime d=LocalDateTime.now();
	d1.add(d);
	employee.setStarttime(d1);
	System.out.println(d1);
	return employeeRepo.save(employee);
}

@Override
public Employee updateEmployee(Employee employee, int Emp_id) {
	LocalDateTime d2=LocalDateTime.now();
	 Employee existemp=employeeRepo.findById(Emp_id).get();
	 System.out.println(Emp_id);
	
	d1.add(d2);
	
	 existemp.setEndtime(d1);
	List<LocalDateTime> start = existemp.getStarttime();
	existemp.setDuration(difftime);
	return employeeRepo.save(existemp);
}

@Override
public Employee getEmployeeById(int id) {
	// TODO Auto-generated method stub
	return null;
}

@Override
public void deleteEmployee(int id) {
	// TODO Auto-generated method stub
	
}

@Override
public List<Employee> getAllEmployee() {
	List<Employee> allemployee = employeeRepo.findAll();
	return allemployee;
}
	
	/*
	 * private Employee dtoToEmployee(EmployeeDto employeeDto) { Employee
	 * employee=new Employee(); employee.setId(employee.getId());
	 * employee.setUserName(employeeDto.getUserName());
	 * employee.setStarttime(employeeDto.getStarttime());
	 * employee.setEndtime(employee.getEndtime());
	 * employee.setDuration(employee.getDuration()); return employee;
	 * 
	 * } public EmployeeDto employeeToDto(Employee employee) { EmployeeDto
	 * employeeDto=new EmployeeDto(); employeeDto.setId(employee.getId());
	 * employeeDto.setUserName(employee.getUserName());
	 * employeeDto.setStarttime(employee.getStarttime());
	 * employeeDto.setEndtime(employee.getEndtime());
	 * employeeDto.setDuration(employee.getDuration()); return employeeDto; }
	 */

}
