package demojava3.demohibernate3.dept.servicesimple;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import demojava3.demohibernate3.dbconnection.Dbconnetion;
import demojava3.demohibernate3.dept.services.FetchDeptService;
import demojava3.demohibernate3.entity.Dept;

public class FetchDeptServiceImple implements FetchDeptService{

	@Override
	public List<Dept> getDepts() {
		
		EntityManager em = Dbconnetion.dbCon().createEntityManager();
		
		Query query = em.createQuery("select d from Dept d");
		List<Dept> l1 = query.getResultList();
		System.out.println(l1);
		// TODO Auto-generated method stub
		return l1;
	}

}
