package tata.demospringboot.controller;

import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import tata.demospringboot.entity.Student;
import tata.demospringboot.serviceimple.StudentServiceImple;

@RestController
@RequestMapping("/Student")
public class StudentController {
	
	private StudentServiceImple studentServiceImple;
	
	@Autowired
	public StudentController(StudentServiceImple studentServiceImple) {
		super();
		this.studentServiceImple = studentServiceImple;
	}

	public StudentController() {
		super();
		// TODO Auto-generated constructor stub
	}

	@GetMapping("/data")
	public List<Student> data(){
				
		List<Student> l1 = studentServiceImple.fetchData();
		return l1;
	}
	@GetMapping("/demo")
	public List<Student> demo()
	{
		List<Student> l1 = studentServiceImple.fetchData();
		int a = 101;
		Iterator<Student> s1= l1.iterator();
		return (List<Student>) s1;
	}
}
