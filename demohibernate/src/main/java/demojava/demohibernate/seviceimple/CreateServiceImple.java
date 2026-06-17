package demojava.demohibernate.seviceimple;

import java.util.Scanner;


import javax.persistence.EntityManager;

import demojava.demohibernate.dbconnection.Dbconnection;
import demojava.demohibernate.entity.Product;
import demojava.demohibernate.sevice.CreateService;


public class CreateServiceImple implements CreateService{

	@Override
	public void addProduct() {
		EntityManager em = Dbconnection.dbCon().createEntityManager();
		em.getTransaction().begin();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Product id:");
		int id = sc.nextInt();
		
		System.out.println("Enter Product Name:");
		String name = sc.next();
		
		System.out.println("Enter Product Price:");
		float price = sc.nextFloat();
		
		System.out.println("Enter Product Description: ");
		String dsecription = sc.next();
		
		System.out.println("Enter Product category:");
		String category = sc.next();
		
		Product p1 = new Product();
		p1.setId(id);
		p1.setName(name);
		p1.setPrice(price);
		p1.setDescription(dsecription);
		p1.setCategory(category);
		
		em.persist(p1);
		em.getTransaction().commit();
		System.out.println("Data Inserted");
 		
	}

}
