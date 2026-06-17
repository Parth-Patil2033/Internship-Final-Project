package tata.demospringboot1.serviceimple;

import java.util.ArrayList;
import java.util.List;

import tata.demospringboot1.entity.Dept;
import tata.demospringboot1.entity.Student;
import tata.demospringboot1.entity.Teacher;
import tata.demospringboot1.service.DeptService;

public class DeptServiceImple implements DeptService{

	@Override
	public List<Dept> fetchDepts() {
		StudentServiceImple st1 = new StudentServiceImple();
		List<Student> stul1 = st1.fetchStudents1();
		
		TeacherServiceImple tt1 = new TeacherServiceImple();
		List<Teacher> teal1=tt1.fetchTeachers1();
		
		Dept d1 = new Dept(201, "CSE", "A", stul1, teal1);
		
		List<Dept> depl1 = new ArrayList<Dept>();
		depl1.add(d1);
		
		StudentServiceImple st2 = new StudentServiceImple();
		List<Student> stul2=st2.fetchStudents2();
		
		TeacherServiceImple tt2 = new TeacherServiceImple();
		List<Teacher> teal2=tt2.fetchTeachers2();
		
		Dept d2 = new Dept(202, "AI", "B", stul2, teal2);
		
		List<Dept> depl2 = new ArrayList<Dept>();
		depl2.add(d2);
		
		List<Dept> allDepts = new ArrayList<Dept>();
		allDepts.add(d1);
		allDepts.add(d2);
		return allDepts;

	}

	

}
