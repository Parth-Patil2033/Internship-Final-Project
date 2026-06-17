package demojava3.demohibernate3.subject.servicesimple;

import java.util.Scanner;

import javax.persistence.EntityManager;

import demojava3.demohibernate3.dbconnection.Dbconnetion;
import demojava3.demohibernate3.entity.Subject;
import demojava3.demohibernate3.subject.services.CreateSubjectService;

public class CreateSubjectServiceImple implements CreateSubjectService {

	@Override
	public Subject addSubject() {
		EntityManager em = Dbconnetion.dbCon().createEntityManager();
		em.getTransaction().begin();
		
		Subject sub = new Subject();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Subject Id: ");
		sub.setId(sc.nextInt());
		
		System.out.println("Enter subject Name: ");
		sub.setName(sc.next());
		
		System.out.println("Enter Subject Author: ");
		sub.setAuthor(sc.next());
		
		em.persist(sub);
		em.getTransaction().commit();
		System.out.println("Suject Added");
		return sub;
		
  		
	}

}
