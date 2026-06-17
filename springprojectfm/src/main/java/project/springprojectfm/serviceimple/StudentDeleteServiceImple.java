package project.springprojectfm.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import project.springprojectfm.repository.StudentRepository;
import project.springprojectfm.service.StudentDeleteService;
@Service
public class StudentDeleteServiceImple implements StudentDeleteService{
	@Autowired
	private StudentRepository studentRepository;
	
	public StudentDeleteServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public void deleteData(int id) {
		// TODO Auto-generated method stub
		studentRepository.deleteById(id);
	}

}
