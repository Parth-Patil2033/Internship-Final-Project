package demojava3.demohibernate3.teacher.servicesimple;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;

import demojava3.demohibernate3.dbconnection.Dbconnetion;
import demojava3.demohibernate3.entity.Subject;
import demojava3.demohibernate3.entity.Teacher;
import demojava3.demohibernate3.subject.services.FetchSubjectService;
import demojava3.demohibernate3.subject.servicesimple.FetchSubjectServiceImple;
import demojava3.demohibernate3.teacher.services.CreateTeacherService;

public class CreateTeacherServiceImple implements CreateTeacherService{
  
	 private FetchSubjectService fetchSubjectService = new FetchSubjectServiceImple();
	@Override
	public Teacher addTeacher() {
		
		EntityManager em = Dbconnetion.dbCon().createEntityManager();
		em.getTransaction().begin();
		
		Teacher t1 = new Teacher();
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Teacher Id: ");
		t1.setId(sc.nextInt());
		
		System.out.println("Enter Teacher Name: ");
		t1.setName(sc.next());
		
		System.out.println("Enter Teacher city: ");
		t1.setCity(sc.next());
		
		System.out.println("Enter Teacher salary: ");
		t1.setSalary(sc.nextFloat());
		
		//Here we pass the subject List
		
		List<Subject> l1 = fetchSubjectService.getSubjects();
		
		t1.setSubjects(l1);
		
		em.persist(t1);
		em.getTransaction().commit();
		
		return t1;
		// TODO Auto-generated method stub
		
	}

}
