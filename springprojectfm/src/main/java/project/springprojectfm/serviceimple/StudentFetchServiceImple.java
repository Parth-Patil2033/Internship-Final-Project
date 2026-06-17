package project.springprojectfm.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import project.springprojectfm.entity.Student;
import project.springprojectfm.repository.StudentRepository;
import project.springprojectfm.service.StudentFetchService;
@Service
public class StudentFetchServiceImple implements StudentFetchService{
	@Autowired
	private StudentRepository studentRepository;
	
	public StudentFetchServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public Student fetchData(int id) {
		// TODO Auto-generated method stub
		return studentRepository.findById(id).get();
	}

}
