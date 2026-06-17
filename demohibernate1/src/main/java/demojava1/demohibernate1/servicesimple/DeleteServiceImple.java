package demojava1.demohibernate1.servicesimple;

import java.util.Scanner;

import javax.persistence.EntityManager;

import demojava1.demohibernate1.dbconnection.Dbconnection;
import demojava1.demohibernate1.entity.Student;
import demojava1.demohibernate1.services.DeleteService;

public class DeleteServiceImple implements DeleteService{

	@Override
	public void deleteStudent() {
		EntityManager em = Dbconnection.dbCon().createEntityManager();
		em.getTransaction().begin();
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Product Id to Delete");
		int id = sc.nextInt();
		
		Student s1 = em.find(Student.class, id);
		em.remove(s1);
		
		em.getTransaction().commit();
		
		System.out.println("Data Deleted Sucessfully");
		
		
	}

}
