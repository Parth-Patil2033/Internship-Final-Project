package amazon.alexa.test;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Scanner;

import amazon.alexa.service.CreateService;
import amazon.alexa.service.DeleteService;
import amazon.alexa.service.FetchService;
import amazon.alexa.service.UpdateService;
import amazon.alexa.serviceimple.CreateServiceImple;
import amazon.alexa.serviceimple.DeleteServiceImple;
import amazon.alexa.serviceimple.FetchServiceImple;
import amazon.alexa.serviceimple.UpdateServiceImple;

public class Test {
	public static void main(String[] args) throws SQLException, IOException {
		System.out.println("Employee Management System");
		System.out.println("1.Add Employee");
		System.out.println("2.Update Employee");
		System.out.println("3.Delete Employee");
		System.out.println("4.Fetch Employee");
		
		System.out.println("Enter Your Choice");
		
		Scanner s2=new Scanner(System.in);
		int x=s2.nextInt();
		
		switch (x) {
		case 1:
			CreateService c1=new CreateServiceImple();
			c1.addEmployee();
			break;
		case 2:
			UpdateService u1=new UpdateServiceImple();
			u1.updateEmployee();
			break;
			
		case 3:
			DeleteService d1= new DeleteServiceImple();
			d1.deleteEmployee();
			break;
		case 4:
			FetchService f1 = new FetchServiceImple();
			f1.fetchEmployee();
			break;
		default:
			break;
		}
	}
}
