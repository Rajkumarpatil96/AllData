package com.SpringBootDemo.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.SpringBootDemo.Repository.EmployeeEntityRepository;
import com.SpringBootDemo.model.Employee;
import com.SpringBootDemo.model.EmployeeEntity;

@Service
public class EmployeeV2ServiceImpl implements EmployeeService {
	@Autowired
	private EmployeeEntityRepository employeeEntityRepository;

	@Override
	public Employee AddEmployee(Employee emp) {
		EmployeeEntity employeeEntity = new EmployeeEntity();
		employeeEntity.setEmployeeId(emp.getEmployeeId());
		employeeEntity.setEmailId(emp.getEmailId());
		employeeEntity.setFirstName(emp.getfirstName());
		employeeEntity.setLastName(emp.getLastName());
		employeeEntity.setDepartment(emp.getDepartment());
		employeeEntityRepository.save(employeeEntity);
		return emp;
	}

	@Override
	public List<Employee> getAllEmployee() {
		List<EmployeeEntity> AllEmp = employeeEntityRepository.findAll();
		Employee employee = new Employee();
		List<Employee> Allemp = new ArrayList();
		for (EmployeeEntity employeeEntity : AllEmp) {
			employee.setDepartment(employeeEntity.getDepartment());
			employee.setEmailId(employeeEntity.getEmailId());
			employee.setEmployeeId(employeeEntity.getEmployeeId());
			employee.setLastname(employeeEntity.getLastName());

			employee.setFirstName(employeeEntity.getFirstName());

		}
		Allemp.add(employee);

		return Allemp;
	}

	@Override
	public Employee getEmployeeById(int id) {
		EmployeeEntity employee = employeeEntityRepository.findById(id).get();
		Employee emp = new Employee();
		BeanUtils.copyProperties(employee, emp);
		//emp.setLastname(employee.getLastName());
		return emp;
	}

	@Override
	public String deleteEmployeeById(int id) {
		employeeEntityRepository.deleteById(id);
		return "employee deleted of this id "+id;
	}

}
