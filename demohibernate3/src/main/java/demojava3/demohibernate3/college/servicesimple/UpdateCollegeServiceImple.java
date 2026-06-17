package demojava3.demohibernate3.college.servicesimple;

import java.util.Scanner;

import javax.persistence.EntityManager;

import demojava3.demohibernate3.college.services.UpdateCollegeService;
import demojava3.demohibernate3.dbconnection.Dbconnetion;
import demojava3.demohibernate3.entity.College;

public class UpdateCollegeServiceImple implements UpdateCollegeService{


	@Override
	public College updateCollege(int regNo) {
		
		EntityManager em = Dbconnetion.dbCon().createEntityManager();
		em.getTransaction().begin();
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter College RegNo to update : ");
		regNo=sc.nextInt();
		
		System.out.println("Enter College Name: ");
		String name=sc.next();
		
		System.out.println("Enter College City: ");
		String city=sc.next();
		
		College c1 = em.find(College.class, regNo);
		
		c1.setRegNo(regNo);
		c1.setName(name);
		c1.setCity(city);
		
		em.merge(c1);
		em.getTransaction().commit();
		
		System.out.println("College Data Updated");
		// TODO Auto-generated method stub
		return c1;
	}

}
