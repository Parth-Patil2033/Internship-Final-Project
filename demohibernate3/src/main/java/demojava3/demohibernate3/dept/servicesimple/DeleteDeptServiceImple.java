package demojava3.demohibernate3.dept.servicesimple;

import java.util.Scanner;

import javax.persistence.EntityManager;

import demojava3.demohibernate3.dbconnection.Dbconnetion;
import demojava3.demohibernate3.dept.services.DeleteDeptService;
import demojava3.demohibernate3.entity.Dept;

public class DeleteDeptServiceImple implements DeleteDeptService{

	@Override
	public Dept deleteDept(int did) {
		
		EntityManager em = Dbconnetion.dbCon().createEntityManager();
		em.getTransaction().begin();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Department Id to delete: ");
		did=sc.nextInt();
		
		Dept d1 = em.find(Dept.class, did);
		em.remove(d1);
		
		em.getTransaction().commit();
		
		// TODO Auto-generated method stub
		return d1;
	}

}
