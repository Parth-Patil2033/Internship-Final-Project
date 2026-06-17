package demojava3.demohibernate3.principal.servicesimple;

import java.util.Scanner;

import javax.persistence.EntityManager;

import demojava3.demohibernate3.dbconnection.Dbconnetion;
import demojava3.demohibernate3.entity.Principal;
import demojava3.demohibernate3.principal.services.DeletePrincipalService;

public class DeletePrincipalServiceImple implements DeletePrincipalService{

	@Override
	public Principal deletePrincipal(int id) {
		EntityManager em = Dbconnetion.dbCon().createEntityManager();
		em.getTransaction().begin();
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Principal Id to delete: ");
		id=sc.nextInt();
		
		Principal p1 = em.find(Principal.class, id);
		em.remove(p1);
		
		em.getTransaction().commit();
		
		// TODO Auto-generated method stub
		return p1;
	}

}
