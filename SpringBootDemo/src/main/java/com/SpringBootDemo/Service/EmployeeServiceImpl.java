package com.SpringBootDemo.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.SpringBootDemo.exception.EmployeeNotFoundException;
import com.SpringBootDemo.model.Employee;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	List<Employee> employees = new ArrayList<>();

	@Override
	public Employee AddEmployee(Employee emp) {
		employees.add(emp);
		return emp;
	}

	@Override
	public List<Employee> getAllEmployee() {
		// TODO Auto-generated method stub
		return employees;
	}

	@Override
	public Employee getEmployeeById(int id) {
		
		return employees
				.stream()
				.filter(employee->employee.getEmployeeId()==id)
				.findFirst()
				.orElseThrow(()->new RuntimeException(""+"emplyee not found "+id) );
	}

	@Override
	public String deleteEmployeeById(int id) {
		employees.stream().filter(e->e.getEmployeeId()==id)
		.findFirst()
		.get();
		employees.remove(id);
		return "Employee deleted with this id:"+id;
	}

	
	
}
