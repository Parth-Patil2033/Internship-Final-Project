package tata.springbootproject3.service;

import java.util.List;

import tata.springbootproject3.entity.Employee;

public interface EmployeeService {
		
	 	List<Employee> fetchData();

	    Employee fetchData(int id);

	    Employee updateData(Employee employee, int id);

	    Employee saveData(Employee employee);

	    void deleteData(int id);
}
