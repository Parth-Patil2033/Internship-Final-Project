package project.springprojectfm.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import project.springprojectfm.entity.Student;
import project.springprojectfm.repository.StudentRepository;
import project.springprojectfm.service.StudentSaveService;
@Service
public class StudentSaveServiceImple implements StudentSaveService{
	@Autowired
	private StudentRepository studentRepository;
	
	public StudentSaveServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public Student saveData(Student student) {
		// TODO Auto-generated method stub
		return studentRepository.save(student);
	}

}
