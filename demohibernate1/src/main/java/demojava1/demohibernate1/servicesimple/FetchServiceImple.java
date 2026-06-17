package demojava1.demohibernate1.servicesimple;

import java.util.Scanner;

import javax.persistence.EntityManager;

import demojava1.demohibernate1.dbconnection.Dbconnection;
import demojava1.demohibernate1.entity.Student;
import demojava1.demohibernate1.services.FetchService;

public class FetchServiceImple implements FetchService{

	@Override
	public void fetchStudent() {
		EntityManager em = Dbconnection.dbCon().createEntityManager();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Id: ");
		int id = sc.nextInt();
		
		Student s1 = em.find(Student.class, id);
		
		System.out.println(s1.getId());
		System.out.println(s1.getName());
		System.out.println(s1.getCity());
		System.out.println(s1.getDept());
		System.out.println(s1.getPercentage());
		System.out.println(s1.getMobileno());
		System.out.println(s1.getAdhar());
		System.out.println(s1.getMailid());
		
		System.out.println("Data is Available");
		
	}

}
