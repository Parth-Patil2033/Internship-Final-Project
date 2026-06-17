package demojava3.demohibernate3.dept.servicesimple;

import java.util.Scanner;

import javax.persistence.EntityManager;

import demojava3.demohibernate3.dbconnection.Dbconnetion;
import demojava3.demohibernate3.dept.services.UpdateDeptService;
import demojava3.demohibernate3.entity.Dept;

public class UpdateDeptServiceImple implements UpdateDeptService{

	@Override
	public Dept updateDept(int did) {
		
		EntityManager em = Dbconnetion.dbCon().createEntityManager();
		em.getTransaction().begin();
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Dept Id to Update: ");
		did = sc.nextInt();
		
		System.out.println("Enter Dept Name: ");
		String name = sc.next();
		
		System.out.println("Enter Dept Building: ");
		String building = sc.next();
		
		Dept d1 = em.find(Dept.class, did);
		
		d1.setDid(did);
		d1.setName(name);
		d1.setBuilding(building);
		
		em.merge(d1);
		em.getTransaction().commit();
		
		System.out.println("Dept Data Updated");
		// TODO Auto-generated method stub
		return d1;
	}

}
