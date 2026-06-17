package demojava3.demohibernate3.student.servicesimple;

import java.util.Scanner;

import javax.persistence.EntityManager;

import demojava3.demohibernate3.dbconnection.Dbconnetion;
import demojava3.demohibernate3.entity.Student;
import demojava3.demohibernate3.student.services.UpdateStudentService;

public class UpdateStudentServiceImple implements UpdateStudentService{

	@Override
	public Student updateStudent(int id) {
		
		EntityManager em = Dbconnetion.dbCon().createEntityManager();
		em.getTransaction().begin();
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Student Id to Update: ");
		id=sc.nextInt();
		
		System.out.println("Enter Student Name: ");
		String name=sc.next();
		
		System.out.println("Enter Student city: ");
		String city = sc.next();
		
		System.out.println("Enter Student Per: ");
		Float per= sc.nextFloat();
		
		Student s1 = em.find(Student.class, id);
		
		s1.setId(id);
		s1.setName(name);
		s1.setCity(city);
		s1.setPer(per);
		
		em.merge(s1);
		em.getTransaction().commit();
		
		System.out.println("Student Data Updated Sucessfully");
		// TODO Auto-generated method stub
		return s1;
	}

}
