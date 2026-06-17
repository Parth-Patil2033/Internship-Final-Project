package demojava.demohibernate.seviceimple;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import demojava.demohibernate.dbconnection.Dbconnection;
import demojava.demohibernate.entity.Product;
import demojava.demohibernate.sevice.FetchAllService;

public class FetchAllServiceImple implements FetchAllService{

	@Override
	public void fetchAll() {
		EntityManager em = Dbconnection.dbCon().createEntityManager();
		Query query = em.createQuery("select p from Product p");
		List<Product> l1  = query.getResultList();
		System.out.println(l1);
		
	}

}
