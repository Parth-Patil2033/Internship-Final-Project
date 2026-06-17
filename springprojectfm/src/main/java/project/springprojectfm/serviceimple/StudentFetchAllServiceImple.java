package project.springprojectfm.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import project.springprojectfm.entity.Student;
import project.springprojectfm.repository.StudentRepository;
import project.springprojectfm.service.StudentFetchAllService;
@Service
public class StudentFetchAllServiceImple implements StudentFetchAllService{
	@Autowired
	private StudentRepository studentRepository;
	
	public StudentFetchAllServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public List<Student> fetchallData() {
		// TODO Auto-generated method stub
		return studentRepository.findAll();
	}

}
