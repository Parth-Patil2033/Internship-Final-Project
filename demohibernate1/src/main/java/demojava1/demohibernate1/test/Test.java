package demojava1.demohibernate1.test;

import java.util.Scanner;

import demojava1.demohibernate1.services.CreateService;
import demojava1.demohibernate1.services.DeleteService;
import demojava1.demohibernate1.services.FetchAllService;
import demojava1.demohibernate1.services.FetchService;
import demojava1.demohibernate1.services.UpdateService;
import demojava1.demohibernate1.servicesimple.CreateServiceImple;
import demojava1.demohibernate1.servicesimple.DeleteServiceImple;
import demojava1.demohibernate1.servicesimple.FetchAllServiceImple;
import demojava1.demohibernate1.servicesimple.FetchServiceImple;
import demojava1.demohibernate1.servicesimple.UpdateServiceImple;

public class Test {
	
	
	public static void main(String[] args) {
		
		while(true) {
		System.out.println("*********Student Data Management ********** ");
		System.out.println("1.Add Student");
		System.out.println("2.DeleteStudent");
		System.out.println("3.FetchStudent");
		System.out.println("4.UpdateStudent");
		System.out.println("5.Fetch All Data");
		
		System.out.println("Enter Your choice");
		
		Scanner sc = new Scanner(System.in);
		int x = sc.nextInt();
		
		switch (x) {
		
		case 1: CreateService c1 = new CreateServiceImple();
				c1.addStudent();
			    break;
			    
		case 2: DeleteService d1 = new DeleteServiceImple();
				d1.deleteStudent();
				break;
				
		case 3: FetchService f1 = new FetchServiceImple();
				f1.fetchStudent();
				break;
				
		case 4: UpdateService u1 = new UpdateServiceImple();
				u1.updateStudent();
				break;
				
		case 5: FetchAllService f2 = new FetchAllServiceImple();
				f2.fetchAll();
				break;
		default:
			break;
		}
		}
	}
}
