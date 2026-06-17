package demojava3.demohibernate3.principal.servicesimple;

import java.util.Scanner;

import javax.persistence.EntityManager;

import demojava3.demohibernate3.dbconnection.Dbconnetion;
import demojava3.demohibernate3.entity.College;
import demojava3.demohibernate3.entity.Principal;
import demojava3.demohibernate3.principal.services.UpdatePrincipalService;

public class UpdatePrincipalServiceImple implements UpdatePrincipalService{

	@Override
	public Principal updatePrincipal(int id) {
		
		EntityManager em = Dbconnetion.dbCon().createEntityManager();
		em.getTransaction().begin();
		
	
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Principal Id to update: ");
		id=sc.nextInt();
		
		System.out.println("Enter Principal Name: ");
		String name = sc.next();
		
		System.out.println("Enter Principal city: ");
		String city = sc.next();
		
		System.out.println("Enter Principal salary: ");
		int salary=sc.nextInt();
		
		
		Principal p1 = em.find(Principal.class, id);
		
		p1.setId(id);
		p1.setName(name);
		p1.setCity(city);
		p1.setSalary(salary);
		
		
		em.merge(p1);
		em.getTransaction().commit();
		
		System.out.println("Principal Data Updated Sucessfully");
		
		// TODO Auto-generated method stub
		return p1;
	}

}
