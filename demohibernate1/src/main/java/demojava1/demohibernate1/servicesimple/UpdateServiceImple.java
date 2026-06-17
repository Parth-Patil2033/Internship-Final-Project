package demojava1.demohibernate1.servicesimple;

import java.util.Scanner;

import javax.persistence.EntityManager;

import demojava1.demohibernate1.dbconnection.Dbconnection;
import demojava1.demohibernate1.entity.Student;
import demojava1.demohibernate1.services.UpdateService;

public class UpdateServiceImple implements UpdateService{

	@Override
	public void updateStudent() {
		EntityManager em = Dbconnection.dbCon().createEntityManager();
		em.getTransaction().begin();
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Id to update :");
		int id = sc.nextInt();
		
		System.out.println("Enter Name:");
		String name= sc.next();
		
		System.out.println("Enter City:");
		String city=sc.next();
		
		System.out.println("Enter Dept: ");
		String dept=sc.next();
		
		System.out.println("Enter Percentage: ");
		float percentage = sc.nextFloat();
		
		System.out.println("Enter Mobile No:");
		String mobileno = sc.next();
		
		System.out.println("Enter Adhar No: ");
		String adhar = sc.next();
		
		System.out.println("Enter MailId: ");
		String mailid = sc.next();
		
		Student s1= em.find(Student.class, id);
		
		s1.setId(id);
		s1.setName(name);
		s1.setCity(city);
		s1.setDept(dept);
		s1.setPercentage(percentage);
		s1.setMobileno(mobileno);
		s1.setAdhar(adhar);
		s1.setMailid(mailid);
		
		em.merge(s1);
		em.getTransaction().commit();
		
		System.out.println("Data Sucessfully Updated");
		
		
 		
	}

}
