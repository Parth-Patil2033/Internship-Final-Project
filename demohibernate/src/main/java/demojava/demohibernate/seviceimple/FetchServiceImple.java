package demojava.demohibernate.seviceimple;

import java.util.Scanner;

import javax.persistence.EntityManager;

import demojava.demohibernate.dbconnection.Dbconnection;
import demojava.demohibernate.entity.Product;
import demojava.demohibernate.sevice.FetchService;

public class FetchServiceImple implements FetchService{

	@Override
	public void fetchProduct() {
		EntityManager em = Dbconnection.dbCon().createEntityManager();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Id: ");
		int id = sc.nextInt();
		
		Product p1= em.find(Product.class, id);
		
		System.out.println(p1.getId());
		System.out.println(p1.getName());
		System.out.println(p1.getPrice());
		System.out.println(p1.getDescription());
		System.out.println(p1.getCategory());
		
		System.out.println("Data is Available");
	}

}
