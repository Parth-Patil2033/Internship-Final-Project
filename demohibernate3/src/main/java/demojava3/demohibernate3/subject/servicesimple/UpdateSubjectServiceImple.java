package demojava3.demohibernate3.subject.servicesimple;

import java.util.Scanner;

import javax.persistence.EntityManager;

import demojava3.demohibernate3.dbconnection.Dbconnetion;
import demojava3.demohibernate3.entity.Subject;
import demojava3.demohibernate3.subject.services.UpdateSubjectService;

public class UpdateSubjectServiceImple implements UpdateSubjectService{

	@Override
	public Subject updateSubject(int id) {
		
		EntityManager em = Dbconnetion.dbCon().createEntityManager();
		em.getTransaction().commit();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Subject Id to Update: ");
		id= sc.nextInt();
		
		System.out.println("Enter Subject Name: ");
		String name= sc.next();
		
		System.out.println("Enter Subject Author : ");
		String Author=sc.next();
		
		Subject s1 = em.find(Subject.class, id);
		
		s1.setId(id);
		s1.setName(name);
		s1.setAuthor(Author);
		
		em.merge(s1);
		em.getTransaction().commit();
		
		System.out.println("Subject Data Updated Sucessfully");
		return s1;
		// TODO Auto-generated method stub
		
	}

}
