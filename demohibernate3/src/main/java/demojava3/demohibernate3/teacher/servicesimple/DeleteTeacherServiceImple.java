package demojava3.demohibernate3.teacher.servicesimple;

import java.util.Scanner;

import javax.persistence.EntityManager;

import demojava3.demohibernate3.dbconnection.Dbconnetion;
import demojava3.demohibernate3.entity.Teacher;
import demojava3.demohibernate3.teacher.services.DeleteTeacherService;

public class DeleteTeacherServiceImple implements DeleteTeacherService{

	@Override
	public Teacher deleteTeacher(int id) {
		
		EntityManager em = Dbconnetion.dbCon().createEntityManager();
		em.getTransaction().begin();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Teacher Id to delete: ");
		id=sc.nextInt();
		
		Teacher t1 = em.find(Teacher.class, id);
		em.remove(t1);
		
		em.getTransaction().commit();
		// TODO Auto-generated method stub
		return t1;
	}

}
