package tata.springbootproject5.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import tata.springbootproject5.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer>{
	
	Employee findById(int id);
	Employee findByName(String name);
	Employee findByCity(String city);
	Employee findBySalary(float salary);
	
	void deleteByName(String name);
}
