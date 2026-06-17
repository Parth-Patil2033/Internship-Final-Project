package tata.demospringboot.serviceimple;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import tata.demospringboot.entity.Address;
import tata.demospringboot.entity.Student;
import tata.demospringboot.service.StudentService;
@Service
public class StudentServiceImple implements StudentService{
	
public List<Student> fetchData(){
		
		Address a1 = new Address(10,"A","Karad","415110");
		Address a2 = new Address(11,"B","Satara","41511");
		Address a3 = new Address(12,"C","Pune","416210");
		Address a4 = new Address(13,"D","Mumbai","412563");
		
		Student s1 = new Student();
		s1.setId(101);
		s1.setName("Max");
		s1.setDept("CS");
		s1.setAddress(a1);
		
		Student s2 = new Student(102,"Jay","QA",a2);
		Student s3 = new Student(103,"Satara","HR",a3);
		Student s4 = new Student(104,"Sujal","DEV",a4);
		
		
		List<Student> l1 = new ArrayList<Student>();
		l1.add(s1);
		l1.add(s2);
		l1.add(s3);
		l1.add(s4);
		
		return l1;
	}
}
