package tata.springbootproject1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tata.springbootproject1.entity.Employee;
import tata.springbootproject1.serviceimple.EmployeeServiceImple;

@RestController
@RequestMapping("/Employee")
public class EmployeeController {
		@Autowired
		private EmployeeServiceImple employeeServiceImple;

		public EmployeeController() {
			super();
			// TODO Auto-generated constructor stub
		}

		public EmployeeController(EmployeeServiceImple employeeServiceImple) {
			super();
			this.employeeServiceImple = employeeServiceImple;
		}
		
		@GetMapping("/data")
		public List<Employee> data()
		{
			return employeeServiceImple.fetchData();
			
		}
		
		@GetMapping("/data1")
		public Employee data1() 
		{
			return employeeServiceImple.getData();
			
		}
		
		@GetMapping("/d1")
		public void d1()
		{
			employeeServiceImple.deleteData();
		}
		
		@GetMapping("/updateEmployee")
		public Employee updateEmployee()
		{
			return employeeServiceImple.updateData();
			
		}
		
		@GetMapping("/saveEmployee")
		public Employee saveEmployee()
		{
			return employeeServiceImple.saveData();
			
		}
		
}

