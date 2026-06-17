package tata.demospringboot1.serviceimple;

import java.util.ArrayList;
import java.util.List;

import tata.demospringboot1.entity.Student;
import tata.demospringboot1.service.StudentService;

public class StudentServiceImple implements StudentService{

	@Override
	public List<Student> fetchStudents1() {
		Student stu1 = new Student(101, "Max", "Satara", 90);
		Student stu2 = new Student(102, "Joe", "Pune", 91);
		Student stu3 = new Student(103, "John", "Kolhapur", 92);
		
		
		List<Student> stul1 = new ArrayList<Student>();
		stul1.add(stu1);
		stul1.add(stu2);
		stul1.add(stu3);
		
		return stul1;
	}

	@Override
	public List<Student> fetchStudents2() {
		Student stu4 = new Student(105, "David", "Sangli", 93);
		Student stu5 = new Student(106, "Sujal", "Satara", 94);
		Student stu6 = new Student(107, "Tim", "Pune", 95);
		
		List<Student> stul2 = new ArrayList<Student>();
		stul2.add(stu4);
		stul2.add(stu5);
		stul2.add(stu6);
		return stul2;
	}

	
}
