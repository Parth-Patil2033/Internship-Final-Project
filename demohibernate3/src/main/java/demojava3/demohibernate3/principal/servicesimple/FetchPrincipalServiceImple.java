package demojava3.demohibernate3.principal.servicesimple;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import demojava3.demohibernate3.dbconnection.Dbconnetion;
import demojava3.demohibernate3.entity.Principal;
import demojava3.demohibernate3.principal.services.FetchPrincipalService;

public class FetchPrincipalServiceImple implements FetchPrincipalService{

	@Override
	public List<Principal> grtPrincipals() {
		
		EntityManager em = Dbconnetion.dbCon().createEntityManager();
		
		Query query = em.createQuery("select p from Principal p");
		List<Principal> l1=query.getResultList();
		System.out.println(l1);
		
		// TODO Auto-generated method stub
		return l1;
	}

}
