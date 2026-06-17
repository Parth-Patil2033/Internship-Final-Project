package demojava1.demohibernate1.servicesimple;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import demojava1.demohibernate1.dbconnection.Dbconnection;
import demojava1.demohibernate1.entity.Student;
import demojava1.demohibernate1.services.FetchAllService;

public class FetchAllServiceImple implements FetchAllService{

	@Override
	public void fetchAll() {
		EntityManager em = Dbconnection.dbCon().createEntityManager();
		Query query = em.createQuery("select s from Student s ");
		List<Student> l1 = query.getResultList();
		System.out.println(l1);
		
	}
	
	

}
