package demojava3.demohibernate3.student.servicesimple;

import java.util.Scanner;

import javax.persistence.EntityManager;

import demojava3.demohibernate3.dbconnection.Dbconnetion;
import demojava3.demohibernate3.entity.Student;
import demojava3.demohibernate3.student.services.CreateStudentService;

public class CreateStudentServiceImple implements CreateStudentService{

	@Override
	public Student addStudent() {
		
		EntityManager em = Dbconnetion.dbCon().createEntityManager();
		em.getTransaction().begin();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student id: ");
		int id=sc.nextInt();
		
		System.out.println("Enter Student name: ");
		String name=sc.next();
		
		System.out.println("Enter Student City: ");
		String city=sc.next();
		
		System.out.println("Enter Student Percentage: ");
		Float per = sc.nextFloat();
		
		Student s1 = new Student();
		s1.setId(id);
		s1.setName(name);
		s1.setCity(city);
		s1.setPer(per);
		
		em.persist(s1);
		em.getTransaction().commit();
		return s1;
		// TODO Auto-generated method stub
		
	}

}
