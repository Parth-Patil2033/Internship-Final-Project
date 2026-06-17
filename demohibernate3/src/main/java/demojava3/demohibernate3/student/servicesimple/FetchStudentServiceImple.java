package demojava3.demohibernate3.student.servicesimple;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import demojava3.demohibernate3.dbconnection.Dbconnetion;
import demojava3.demohibernate3.entity.Student;
import demojava3.demohibernate3.student.services.FetchStudentService;

public class FetchStudentServiceImple implements FetchStudentService{

	@Override
	public List<Student> getStudents() {
		
		EntityManager em = Dbconnetion.dbCon().createEntityManager();
		
		Query query = em.createQuery("select s from Student s");
		List<Student> l1 = query.getResultList();
		System.out.println(l1);
		// TODO Auto-generated method stub
		return l1;
	}

}
