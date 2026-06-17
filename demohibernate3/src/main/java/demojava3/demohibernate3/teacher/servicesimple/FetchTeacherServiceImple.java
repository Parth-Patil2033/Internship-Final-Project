package demojava3.demohibernate3.teacher.servicesimple;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import demojava3.demohibernate3.dbconnection.Dbconnetion;
import demojava3.demohibernate3.entity.Subject;
import demojava3.demohibernate3.entity.Teacher;
import demojava3.demohibernate3.teacher.services.FetchTeacherService;

public class FetchTeacherServiceImple implements FetchTeacherService{

	@Override
	public 
	List<Teacher> getsTeachers() {
		
		EntityManager em = Dbconnetion.dbCon().createEntityManager();
		
		Query q=em.createQuery("select t from Teacher t");
		List<Teacher> l1 = q.getResultList();
		System.out.println(l1);
		
		// TODO Auto-generated method stub
		return l1;
	}

}
