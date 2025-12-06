package com.oneable.track.Service.iface;

import java.util.List;

import com.oneable.track.entity.Employee;

public interface EmployeeServiceIface {
	Employee createEmployee(Employee employee);
	Employee updateEmployee(Employee employee,int Emp_id);
	Employee getEmployeeById(int id);
	void deleteEmployee(int id);
	List<Employee>getAllEmployee();

}
