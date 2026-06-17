package tata.springbootproject5.controller;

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

import tata.springbootproject5.entity.Dept;
import tata.springbootproject5.repository.DeptRepository;

@RestController
@RequestMapping("/Main")
public class DeptController {
	@Autowired
	private DeptRepository deptRepository;
	
	@GetMapping("/Dept")
	public ResponseEntity<List<Dept>> getDeptEntity()
	{
		List<Dept> l1 = deptRepository.findAll();
		return new ResponseEntity<List<Dept>>(l1,HttpStatus.OK);
		
	}
	
	@GetMapping("/Dept/{id}")
	public Dept getId(@PathVariable int id)
	{
		Dept d1 = deptRepository.findByDid(id);
		return d1;
	}
	
	@GetMapping("/Dept/{name}")
	public Dept getName(@PathVariable String name)
	{	
		Dept d1 = deptRepository.findByName(name);
		return d1;
	}
	
	@PostMapping("/saveDept")
	public Dept addDept(@RequestBody Dept dept)
	{
		return deptRepository.save(dept);
		
	}
	
	@PutMapping("/updateDept/{did}")
	public Dept updateDept(@RequestBody Dept dept,@PathVariable int did)
	{	
		Dept d1 = deptRepository.findByDid(did);
		d1.setName(dept.getName());
		d1.setEmployees(dept.getEmployees());
		return deptRepository.save(d1);
		
	}
	
	@DeleteMapping("/deleteDept/{id}")
	public void deleteDept(@PathVariable int id)
	{
		deptRepository.deleteById(id);
	}
	
	@DeleteMapping("/deleteDept/{name}")
	public void deleteDept(@PathVariable String name)
	{
		deptRepository.deleteByName(name);
	}
}
