package demojava3.demohibernate3.dept.servicesimple;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;

import demojava3.demohibernate3.dbconnection.Dbconnetion;
import demojava3.demohibernate3.dept.services.CreateDeptService;
import demojava3.demohibernate3.entity.Dept;
import demojava3.demohibernate3.entity.Student;
import demojava3.demohibernate3.entity.Teacher;
import demojava3.demohibernate3.student.services.FetchStudentService;
import demojava3.demohibernate3.student.servicesimple.FetchStudentServiceImple;
import demojava3.demohibernate3.teacher.services.FetchTeacherService;
import demojava3.demohibernate3.teacher.servicesimple.FetchTeacherServiceImple;

public class CreateDeptServiceImple implements CreateDeptService{
	private FetchStudentService fetchStudentService = new FetchStudentServiceImple();
	private FetchTeacherService fetchTeacherService = new FetchTeacherServiceImple();
	@Override
	public Dept addDept() {
		
		EntityManager em = Dbconnetion.dbCon().createEntityManager();
		em.getTransaction().begin();
		
		Scanner sc = new Scanner(System.in);
		Dept d1 = new Dept();
		
		System.out.println("Enter Dept id: ");
		d1.setDid(sc.nextInt());
		
		System.out.println("Enter Dept Name: ");
		d1.setName(sc.next());
		
		System.out.println("Enter Dept Building: ");
		d1.setBuilding(sc.next());
		
		List<Teacher> l1 = fetchTeacherService.getsTeachers();
		d1.setTeachers(l1);
		
		List<Student> l2 = fetchStudentService.getStudents();
		d1.setStudents(l2);
		
		em.persist(d1);
		em.getTransaction().commit();
		return d1;
	}

}
