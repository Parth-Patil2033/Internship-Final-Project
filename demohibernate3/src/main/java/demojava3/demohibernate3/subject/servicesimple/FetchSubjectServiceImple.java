package demojava3.demohibernate3.subject.servicesimple;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import demojava3.demohibernate3.dbconnection.Dbconnetion;
import demojava3.demohibernate3.entity.Subject;
import demojava3.demohibernate3.subject.services.FetchSubjectService;

public class FetchSubjectServiceImple implements FetchSubjectService {

	@Override
	public List<Subject> getSubjects() {
		
		EntityManager em = Dbconnetion.dbCon().createEntityManager();
		
		Query query = em.createQuery("select s from Subject s");
		List<Subject> l1= query.getResultList();
		System.out.println(l1);
		
		// TODO Auto-generated method stub
		return l1;
	}

}
