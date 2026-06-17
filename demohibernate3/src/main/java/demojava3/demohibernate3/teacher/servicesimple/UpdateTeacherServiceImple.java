package demojava3.demohibernate3.teacher.servicesimple;

import java.util.Scanner;

import javax.persistence.EntityManager;

import demojava3.demohibernate3.dbconnection.Dbconnetion;
import demojava3.demohibernate3.entity.Teacher;
import demojava3.demohibernate3.teacher.services.UpdateTeacherService;

public class UpdateTeacherServiceImple implements UpdateTeacherService{

	@Override
	public Teacher updateTeacher(int id) {
		
		EntityManager em = Dbconnetion.dbCon().createEntityManager();
		em.getTransaction().begin();
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter Teacher Id to update: ");
		id = scanner.nextInt();
		
		System.out.println("Enter Teacher Name: ");
		String name=scanner.next();
		
		System.out.println("Enter Teacher City");
		String city=scanner.next();
		
		System.out.println("Enter Teacher Salary: ");
		float salary=scanner.nextFloat();
		
		Teacher t1 = em.find(Teacher.class, id);
		
		t1.setId(id);
		t1.setName(name);
		t1.setCity(city);
		t1.setSalary(salary);
		
		em.merge(t1);
		em.getTransaction().commit();
		
		System.out.println("Teacher Data Updated Sucessfully");
		
		// TODO Auto-generated method stub
		return t1;
	}

}
