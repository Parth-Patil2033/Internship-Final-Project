package tata.springbootproject5.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tata.springbootproject5.entity.Employee;
import tata.springbootproject5.repository.EmployeeRepository;

@RestController
@RequestMapping("/Home")
public class EmployeeController {
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@GetMapping("/Employee")
	public ResponseEntity<List<Employee>> getEmployeeEntity()
	{
		List<Employee> l1 = employeeRepository.findAll();
		return new ResponseEntity<List<Employee>>(l1,HttpStatus.OK);
		
	}
	
	@GetMapping("/Employee/{id}")
	public Employee getId(@PathVariable int id)
	{
		Employee e1 = employeeRepository.findById(id);
		return e1;
		
	}
	
	@GetMapping("/Employee/{name}")
	public Employee getName(@PathVariable String name)
	{
		Employee e1=employeeRepository.findByName(name);
		return e1;
	}
	
	@GetMapping("/Employee/{city}")
	public Employee getCity(@PathVariable String city) 
	{
		Employee e1 = employeeRepository.findByCity(city);
		return e1;
	}
	
	@GetMapping("/Employee/{salary}")
	public Employee getSalary(@PathVariable float salary) 
	{
		Employee e1 = employeeRepository.findBySalary(salary);
		return e1;
	}
	
	@PostMapping("/saveEmp")
	public Employee addEmployee(@RequestBody Employee employee)
	{
		return employeeRepository.save(employee);
		
	}
	
	@PutMapping("/updateEmp/{id}")
	public Employee updateData(@RequestBody Employee employee, @PathVariable int id) {
		
		Employee e1 = employeeRepository.findById(id);
		e1.setName(employee.getName());
		e1.setCity(employee.getCity());
		e1.setSalary(employee.getSalary());
		
		return employeeRepository.save(e1);
	}
	
	@DeleteMapping("/deleteEmp/{id}")
	public void deleteData(@PathVariable int id) {
		
		employeeRepository.deleteById(id);
	}
	
	@DeleteMapping("/deleteEmp/{name}")
	public void deleteData(@PathVariable String name)
	{
		employeeRepository.deleteByName(name);
	}
}
