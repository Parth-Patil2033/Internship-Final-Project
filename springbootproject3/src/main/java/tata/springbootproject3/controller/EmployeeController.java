package tata.springbootproject3.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tata.springbootproject3.entity.Employee;
import tata.springbootproject3.serviceimple.EmployeeServiceImple;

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
		
		@GetMapping("/All")
		public ResponseEntity<List<Employee>> allData()
		{
			List<Employee> l1 = employeeServiceImple.fetchData();
			return new ResponseEntity<List<Employee>>(l1,HttpStatus.OK);
		}

		@GetMapping("/single/{id}")
		public ResponseEntity<Employee> singleData(@PathVariable int id)
		{
			Employee l1 = employeeServiceImple.fetchData(id);
			return new ResponseEntity<Employee>(l1, HttpStatus.OK);
			
		}
		
		@PutMapping("/update/{id}")
		public ResponseEntity<Employee> updateProduct(@RequestBody Employee product,@PathVariable int id)
		{
			Employee p1=employeeServiceImple.updateData(product, id);
			return new ResponseEntity<Employee>(p1,HttpStatus.CREATED);
			
		}
		
		@PostMapping("/save")
		public ResponseEntity<Employee> saveProduct(@RequestBody Employee product)
		{
			Employee p1=employeeServiceImple.saveData(product);
			return new ResponseEntity<Employee>(p1,HttpStatus.CREATED);
			
		}
		
		@DeleteMapping("/delete/{id}")
		public ResponseEntity<String> deleteEmployee(@PathVariable int id) {

		    employeeServiceImple.deleteData(id);

		    return new ResponseEntity<String>(
		            "Employee Deleted Successfully",
		            HttpStatus.OK);
		}
}
