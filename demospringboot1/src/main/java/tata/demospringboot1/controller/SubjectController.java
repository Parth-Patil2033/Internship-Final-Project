package tata.demospringboot1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tata.demospringboot1.serviceimple.SubjectServiceImple;

@RestController
@RequestMapping("/Subject")
public class SubjectController {

	private SubjectServiceImple subjectServiceImple;
	
	@Autowired
	public SubjectController(SubjectServiceImple subjectServiceImple) {
		super();
		this.subjectServiceImple = subjectServiceImple;
	}

	public SubjectController() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public List<Subject> Data()
	{
		
		
	}
}
