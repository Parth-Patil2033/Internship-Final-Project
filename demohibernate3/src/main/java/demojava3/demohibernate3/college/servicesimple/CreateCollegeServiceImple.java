package demojava3.demohibernate3.college.servicesimple;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;

import demojava3.demohibernate3.college.services.CreateCollegeService;
import demojava3.demohibernate3.dbconnection.Dbconnetion;
import demojava3.demohibernate3.dept.services.FetchDeptService;
import demojava3.demohibernate3.dept.servicesimple.FetchDeptServiceImple;
import demojava3.demohibernate3.entity.College;
import demojava3.demohibernate3.entity.Dept;

public class CreateCollegeServiceImple implements CreateCollegeService{

	private FetchDeptService fetchDeptService = new FetchDeptServiceImple();
	@Override
	public College addCollege() {
		// TODO Auto-generated method stub
		
		EntityManager em = Dbconnetion.dbCon().createEntityManager();
		em.getTransaction().begin();
		
		Scanner sc = new Scanner(System.in);
		College c1 = new College();
		
		System.out.println("Enter College RegNo.: ");
		c1.setRegNo(sc.nextInt());
		
		System.out.println("Enter College Name: ");
		c1.setName(sc.next());
		
		System.out.println("Enter College city: ");
		c1.setCity(sc.next());
		
		List<Dept> l1 = fetchDeptService.getDepts();
		c1.setDepts(l1);
		
		em.persist(c1);
		em.getTransaction().commit();
		return c1;
		
	}

}
