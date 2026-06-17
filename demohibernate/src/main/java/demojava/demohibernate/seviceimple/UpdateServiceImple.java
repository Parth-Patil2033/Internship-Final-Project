package demojava.demohibernate.seviceimple;

import java.util.Scanner;

import javax.persistence.EntityManager;

import demojava.demohibernate.dbconnection.Dbconnection;
import demojava.demohibernate.entity.Product;
import demojava.demohibernate.sevice.UpdateService;

public class UpdateServiceImple implements UpdateService{

	@Override
	public void updateProduct() {
		EntityManager em = Dbconnection.dbCon().createEntityManager();
		em.getTransaction().begin();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Product id to update : ");
		int id = sc.nextInt();
		System.out.println("Eneter Product Name: ");
		String name = sc.next();
		System.out.println("Enter Product Price: ");
		float price = sc.nextFloat();
		System.out.println("Enter Product Description: ");
		String description = sc.next(); 
		System.out.println("Enter Category of Product: ");
		String category = sc.next();
		
		Product p1=em.find(Product.class, id);
		p1.setId(id);
		p1.setName(name);
		p1.setPrice(price);
		p1.setDescription(description);
		p1.setCategory(category);
		
		em.merge(p1);
		
		em.getTransaction().commit();
		
		System.out.println("Data Updated Sucessfully");
		
	}

}
