package tata.springbootproject3.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tata.springbootproject3.entity.Employee;
import tata.springbootproject3.repository.EmployeeRepository;
import tata.springbootproject3.service.EmployeeService;
@Service
public class EmployeeServiceImple implements EmployeeService{
	@Autowired
	private EmployeeRepository employeeRepository;
	
	public EmployeeServiceImple(EmployeeRepository employeeRepository) {
		super();
		this.employeeRepository = employeeRepository;
	}

	public EmployeeServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public List<Employee> fetchData() {
		// TODO Auto-generated method stub
		return employeeRepository.findAll();
	}

	@Override
	public Employee fetchData(int id) {
		// TODO Auto-generated method stub
		Employee employee = employeeRepository.findById(id).get();
		return employee;
	}

	@Override
	public Employee updateData(Employee employee, int id) {
		// TODO Auto-generated method stub
		Employee e1 = employeeRepository.findById(id).get();
		e1.setName(employee.getName());
		e1.setCity(employee.getCity());
		e1.setSalary(employee.getSalary());
		
		return employeeRepository.save(e1);
	}

	@Override
	public Employee saveData(Employee employee) {
		// TODO Auto-generated method stub
		return employeeRepository.save(employee);
	}

	@Override
	public void deleteData(int id) {
		// TODO Auto-generated method stub
		employeeRepository.deleteById(id);
	}

}
