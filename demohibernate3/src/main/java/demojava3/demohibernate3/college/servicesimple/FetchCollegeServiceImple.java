package demojava3.demohibernate3.college.servicesimple;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import demojava3.demohibernate3.college.services.FetchCollegeService;
import demojava3.demohibernate3.dbconnection.Dbconnetion;
import demojava3.demohibernate3.entity.College;

public class FetchCollegeServiceImple implements FetchCollegeService{

	@Override
	public List<College> getsColleges() {
		
		EntityManager em = Dbconnetion.dbCon().createEntityManager();
		
		Query query = em.createQuery("select c from College c");
		List<College> l1 = query.getResultList();
		System.out.println(l1);
		// TODO Auto-generated method stub
		return l1;
	}

}
