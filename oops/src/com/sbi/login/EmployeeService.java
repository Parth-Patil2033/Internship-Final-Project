package com.sbi.login;

import java.util.List;

public interface EmployeeService {
	
	Employee addEmployee(Employee employee);
	Employee updateEmployee(Employee employee,int id);
	int deleteEmployee(int id);
	Employee fetchEmployee(int id);
	List<Employee> fetchEmployee();
	

}
