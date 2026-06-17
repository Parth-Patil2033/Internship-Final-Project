package demojava1.demohibernate1.servicesimple;

import java.util.Scanner;

import javax.persistence.EntityManager;

import demojava1.demohibernate1.dbconnection.Dbconnection;
import demojava1.demohibernate1.entity.Student;
import demojava1.demohibernate1.services.CreateService;

public class CreateServiceImple implements CreateService{

	@Override
	public void addStudent() {
		EntityManager em = Dbconnection.dbCon().createEntityManager();
		em.getTransaction().begin();
		
		Student s1 = new Student();
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Id: ");
		s1.setId(sc.nextInt());
		
		System.out.println("Enter Name : ");
		s1.setName(sc.next());
		
		System.out.println("Enter city: ");
		s1.setCity(sc.next());
		
		System.out.println("Enter Dept: ");
		s1.setDept(sc.next());
		
		System.out.println("Enter your Percentage : ");
		s1.setPercentage(sc.nextFloat());
		
		System.out.println("Enter Mobile No.: ");
		s1.setMobileno(sc.next());
		
		System.out.println("Enter Adhar No: ");
		s1.setAdhar(sc.next());
		
		System.out.println("Enter MailId : ");
		s1.setMailid(sc.next());
		
		em.persist(s1);
		em.getTransaction().commit();
		System.out.println("Data Added Sucessfully");
		
	}

}
