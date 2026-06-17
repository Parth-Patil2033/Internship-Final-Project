package demojava3.demohibernate3.student.servicesimple;

import java.util.Scanner;

import javax.persistence.EntityManager;

import demojava3.demohibernate3.dbconnection.Dbconnetion;
import demojava3.demohibernate3.entity.Student;
import demojava3.demohibernate3.student.services.DeleteStudentService;

public class DeleteStudentServiceImple implements DeleteStudentService{

	@Override
	public Student deleteStudent(int id) {
		// TODO Auto-generated method stub
		
		EntityManager em = Dbconnetion.dbCon().createEntityManager();
		em.getTransaction().begin();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student Id to delete: ");
		id=sc.nextInt();
		
		Student s1= em.find(Student.class, id);
		em.remove(s1);
		
		em.getTransaction().commit();
		
		return s1;
	}

}
