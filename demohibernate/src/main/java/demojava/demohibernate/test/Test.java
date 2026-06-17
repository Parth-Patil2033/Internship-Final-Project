package demojava.demohibernate.test;

import java.util.Scanner;

import demojava.demohibernate.sevice.CreateService;
import demojava.demohibernate.sevice.DeleteService;
import demojava.demohibernate.sevice.FetchAllService;
import demojava.demohibernate.sevice.FetchService;
import demojava.demohibernate.sevice.UpdateService;
import demojava.demohibernate.seviceimple.CreateServiceImple;
import demojava.demohibernate.seviceimple.DeleteServiceImple;
import demojava.demohibernate.seviceimple.FetchAllServiceImple;
import demojava.demohibernate.seviceimple.FetchServiceImple;
import demojava.demohibernate.seviceimple.UpdateServiceImple;

public class Test {
	public static void main(String[] args) {
		
		while(true) {
		System.out.println("*********Product Management System*********");
		System.out.println("1.Add Product");
		System.out.println("2.Delete Product");
		System.out.println("3.Fetch Product");
		System.out.println("4.Update Product");
		System.out.println("5.Fetch All Data");
		System.out.println("Enter Your Choice");
		
	
		Scanner scanner = new Scanner(System.in);
		int x = scanner.nextInt();
		
		switch(x) {
			
		case 1:
			CreateService c1 = new CreateServiceImple();
			c1.addProduct();
			break;
			
		case 2:
			DeleteService d1 = new DeleteServiceImple();
			d1.deleteProduct();
			break;
			
		case 3:
			FetchService f1 = new FetchServiceImple();
			f1.fetchProduct();
			break;
			
		case 4: 
			UpdateService u1 = new UpdateServiceImple();
			u1.updateProduct();
			break;
			
		case 5 : 
			FetchAllService f2 = new FetchAllServiceImple();
			f2.fetchAll();
			break;
		
		}
		
	}
	}
}
