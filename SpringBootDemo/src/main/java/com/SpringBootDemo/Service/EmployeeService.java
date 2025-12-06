package com.SpringBootDemo.Service;

import java.util.List;

import com.SpringBootDemo.model.Employee;

public interface EmployeeService {
Employee AddEmployee(Employee emp);

List<Employee> getAllEmployee();

Employee getEmployeeById(int id);

String deleteEmployeeById(int id);
}
