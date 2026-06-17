package demojava.demohibernate.seviceimple;

import java.util.Scanner;

import javax.persistence.EntityManager;

import demojava.demohibernate.dbconnection.Dbconnection;
import demojava.demohibernate.entity.Product;
import demojava.demohibernate.sevice.DeleteService;

public class DeleteServiceImple implements DeleteService{

	@Override
	public void deleteProduct() {
		EntityManager em = Dbconnection.dbCon().createEntityManager();
		em.getTransaction().begin();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Product id to delete: ");
		int id = sc.nextInt();
		
		Product p1 = em.find(Product.class, id);
		em.remove(p1);
		
		em.getTransaction().commit();
		System.out.println("Data Deleted Successfully");
		
	}

}
