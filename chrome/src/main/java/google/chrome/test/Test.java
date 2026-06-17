package google.chrome.test;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Scanner;

import google.chrome.service.CreateService;
import google.chrome.service.DeleteService;
import google.chrome.service.FetchService;
import google.chrome.service.UpdateService;
import google.chrome.serviceimple.CreateServiceImple;
import google.chrome.serviceimple.DeleteServiceImple;
import google.chrome.serviceimple.FetchServiceImple;
import google.chrome.serviceimple.UpdateServiceImple;

public class Test {
	public static void main(String[] args) throws SQLException, IOException {
		System.out.println("Student Management System");
		System.out.println("1.Add Student");
		System.out.println("2.Delete Student");
		System.out.println("3.Update Student");
		System.out.println("4.Fetch Student");
		
		System.out.println("Enter Your Choice");
		
		Scanner s1 = new Scanner(System.in);
		
		int x=s1.nextInt();
		switch (x) {
		case 1:
			
			CreateService c1=new CreateServiceImple();
			c1.addStudent();

			break;
		case 2:
			
			DeleteService d1=new DeleteServiceImple();
			d1.deleteStudent();

			break;
		case 3:

			UpdateService u1 =new UpdateServiceImple();
			u1.UpdateStudent();
			
			break;
		case 4:
			FetchService f1 = new FetchServiceImple();
			f1.fetchStudent();
			break;

		default: System.out.println("Enter proper input");
			break;
		}
	}

}
