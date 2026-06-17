package tata.springbootproject.service;

import java.util.List;

import tata.springbootproject.entity.Employee;

public interface EmployeeService {
		List<Employee> fetchData();
		Employee getData();
		void deleteData();
		Employee updateData();
		Employee saveData();
}
