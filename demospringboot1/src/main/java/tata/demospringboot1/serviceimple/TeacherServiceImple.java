package tata.demospringboot1.serviceimple;

import java.util.ArrayList;
import java.util.List;

import tata.demospringboot1.entity.Subject;
import tata.demospringboot1.entity.Teacher;
import tata.demospringboot1.service.TeacherService;

public class TeacherServiceImple implements TeacherService{

	@Override
	public List<Teacher> fetchTeachers1() {
		
		SubjectServiceImple ss1 = new SubjectServiceImple();
		List<Subject> subl1 = ss1.fetchSubjects1();
		Teacher t1=new Teacher(51, "Prof.Kadam", "Satara", 25000,subl1);		
		
		List<Teacher> teal1 = new ArrayList<Teacher>();
		teal1.add(t1);
		
		return teal1;
	}

	@Override
	public List<Teacher> fetchTeachers2() {
		
		SubjectServiceImple ss2 = new SubjectServiceImple();
		List<Subject> subl2 = ss2.fetchSubjects2();
		Teacher t2=new Teacher(61, "Prof.Shinde", "Pune", 45000, subl2);
		
		List<Teacher> teal2 = new ArrayList<Teacher>();
		teal2.add(t2);
		
		return teal2;
	}

	
}
