package tata.springbootproject1.service;

import java.util.List;

import tata.springbootproject1.entity.Employee;

public interface EmployeeService {
		public List<Employee> fetchData();
		Employee getData();
		void deleteData();
		Employee updateData();
		Employee saveData();
		
}
