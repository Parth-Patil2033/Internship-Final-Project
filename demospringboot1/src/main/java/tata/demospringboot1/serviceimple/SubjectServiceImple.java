package tata.demospringboot1.serviceimple;

import java.util.ArrayList;
import java.util.List;

import tata.demospringboot1.entity.Subject;
import tata.demospringboot1.service.SubjectService;

public class SubjectServiceImple implements SubjectService{

	@Override
	public List<Subject> fetchSubjects1() {
		Subject s1 = new Subject(10,"Java","abc");
		Subject s2 = new Subject(11,"Python","efg");
		
		List<Subject> subl1 = new ArrayList<Subject>();
		subl1.add(s1);
		subl1.add(s2);
		
		return subl1;
	}

	@Override
	public List<Subject> fetchSubjects2() {
		Subject s3 = new Subject(12,"C++","def");
		Subject s4 = new Subject(13,"ML","lmn");
		
		List<Subject> subl2 = new ArrayList<Subject>();
		subl2.add(s3);
		subl2.add(s4);
		
		return subl2;
	}

	
}
