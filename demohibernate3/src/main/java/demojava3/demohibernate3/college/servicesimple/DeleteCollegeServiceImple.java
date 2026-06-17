package demojava3.demohibernate3.college.servicesimple;

import java.util.Scanner;

import javax.persistence.EntityManager;

import demojava3.demohibernate3.college.services.DeleteCollegeService;
import demojava3.demohibernate3.dbconnection.Dbconnetion;
import demojava3.demohibernate3.entity.College;

public class DeleteCollegeServiceImple implements DeleteCollegeService{

	@Override
	public College deleteCollege(int regNo) {
		
		EntityManager em = Dbconnetion.dbCon().createEntityManager();
		em.getTransaction().begin();
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter College Reg No to delete: ");
		regNo=sc.nextInt();
		
		College c1 = em.find(College.class, regNo);
		em.remove(c1);
		
		em.getTransaction().commit();
		
				
		// TODO Auto-generated method stub
		return c1;
	}

}
