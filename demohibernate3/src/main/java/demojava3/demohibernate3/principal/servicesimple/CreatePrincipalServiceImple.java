package demojava3.demohibernate3.principal.servicesimple;

import java.util.Scanner;


import javax.persistence.EntityManager;

import demojava3.demohibernate3.dbconnection.Dbconnetion;
import demojava3.demohibernate3.entity.College;
import demojava3.demohibernate3.entity.Principal;
import demojava3.demohibernate3.principal.services.CreatePrincipalService;

public class CreatePrincipalServiceImple implements CreatePrincipalService{

	@Override
	public Principal addPrincipal() {
		
		EntityManager em = Dbconnetion.dbCon().createEntityManager();
		em.getTransaction().begin();
		
		Scanner sc = new Scanner(System.in);
		Principal p1 = new Principal();
		
		
		System.out.println("Enter Principal id: ");
		int id = sc.nextInt();
		
		System.out.println("Enter Principal name: ");
		String name=sc.next();
		
		System.out.println("Enter Principal city: ");
		String city= sc.next();
		
		System.out.println("Enter Principal salary");
		int salary=sc.nextInt();
		
		
		System.out.println("Enter College Reg No.: ");
		int regNo=sc.nextInt();
		
		College c1 = em.find(College.class, regNo);
		
		p1.setId(id);
		p1.setName(name);
		p1.setCity(city);
		p1.setSalary(salary);
		p1.setCollege(c1);
		
		em.persist(p1);
		em.getTransaction().commit();
			
		return p1;
		// TODO Auto-generated method stub
		
	}

}
