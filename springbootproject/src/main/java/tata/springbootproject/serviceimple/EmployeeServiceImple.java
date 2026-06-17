package tata.springbootproject.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tata.springbootproject.entity.Employee;
import tata.springbootproject.repository.EmployeeRepository;
import tata.springbootproject.service.EmployeeService;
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
		List<Employee> l1 = employeeRepository.findAll();
		return l1;
	}

	@Override
	public Employee getData() {
		int id=2;
		return employeeRepository.findById(id).get();
	}

	@Override
	public void deleteData() {
		// TODO Auto-generated method stub
		int id=2;
		employeeRepository.deleteById(id);
	}

	@Override
	public Employee updateData() {
		int id=1;
		Employee e1 = employeeRepository.findById(id).get();
		e1.setId(1);
		e1.setName("Onkar");
		e1.setCity("Sangli");
		e1.setSalary(55000);
		
		return employeeRepository.save(e1);
	}

	@Override
	public Employee saveData() {
		
		int id=1;
		Employee e1 = new Employee();
		e1.setId(1);
		e1.setName("Onkar");
		e1.setCity("Sangli");
		e1.setSalary(55000);
		
		return employeeRepository.save(e1);
	}

	
	
}
