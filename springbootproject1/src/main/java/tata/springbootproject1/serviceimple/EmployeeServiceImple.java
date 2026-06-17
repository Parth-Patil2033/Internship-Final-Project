package tata.springbootproject1.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tata.springbootproject1.entity.Address;
import tata.springbootproject1.entity.Employee;
import tata.springbootproject1.repository.EmployeeRepository;
import tata.springbootproject1.service.EmployeeService;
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
		List<Employee> l1 = employeeRepository.findAll();
		return l1;
	}

	@Override
	public Employee getData() {
		int id=102;		
		return employeeRepository.findById(id).get();
	}

	@Override
	public void deleteData() {
		int id=102;
		employeeRepository.deleteById(id);
		
	}

	@Override
	public Employee updateData() {
		int id=101;
		Employee e1 = employeeRepository.findById(id).get();
		e1.setId(101);
		e1.setName("Karan");
		e1.setDept("QA");
		e1.setSalary(85000);

		return employeeRepository.save(e1);
	}

	@Override
	public Employee saveData() {
		int id=101;
		Employee e1 = new Employee();
		e1.setId(101);
		e1.setName("Karan");
		e1.setDept("QA");
		e1.setSalary(85000);

		return employeeRepository.save(e1);
	}

		
}
