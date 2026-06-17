package demojava3.demohibernate3.subject.servicesimple;

import java.util.Scanner;

import javax.persistence.EntityManager;

import demojava3.demohibernate3.dbconnection.Dbconnetion;
import demojava3.demohibernate3.entity.Subject;
import demojava3.demohibernate3.subject.services.DeleteSubjectService;

public class DeleteSubjectServiceImple implements DeleteSubjectService{

	@Override
	public Subject deleteSubject(int id) {
		
		EntityManager em = Dbconnetion.dbCon().createEntityManager();
		em.getTransaction().begin();
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Subject Id to Delete: ");
		id = sc.nextInt();
		
		Subject s1 = em.find(Subject.class, id);
		em.remove(s1);
		
		em.getTransaction().commit();
				
		// TODO Auto-generated method stub
		return s1;
	}

}
