package project.springprojectfm.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import project.springprojectfm.entity.Student;
import project.springprojectfm.repository.StudentRepository;
import project.springprojectfm.service.StudentUpdateService;
@Service
public class StudentUpdateServiceImple implements StudentUpdateService{
	@Autowired
	private StudentRepository studentRepository;
	
	public StudentUpdateServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public Student updateData(Student student, int id) {
		// TODO Auto-generated method stub
		Student s1 = studentRepository.findById(id).get();
		s1.setName(student.getName());
		s1.setCity(student.getCity());
		s1.setPincode(student.getPincode());
		return studentRepository.save(s1);
	}

}
