package openai.chatgpt.test;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Scanner;

import openai.chatgpt.service.CreateService;
import openai.chatgpt.service.DeleteService;
import openai.chatgpt.service.FetchService;
import openai.chatgpt.service.UpdateService;
import openai.chatgpt.serviceimple.CreateServiceImple;
import openai.chatgpt.serviceimple.DeleteServiceImple;
import openai.chatgpt.serviceimple.FetchServiceImple;
import openai.chatgpt.serviceimple.UpdateServiceImple;

public class Test {
		public static void main(String[] args) throws SQLException, IOException {
			
			Scanner sc = new Scanner(System.in);
			System.out.println("Employee Management System");
			System.out.println("1.Add Employee Data");
			System.out.println("2.Delete Employee Data");
			System.out.println("3.Fetch Employee Data");
			System.out.println("4.Update Employee Data");
			System.out.println("Enter the Number");
			int x = sc.nextInt();
			
			switch(x) {
			case 1:
				CreateService c1= new CreateServiceImple();
				c1.addEmployee();
			    break;
			
			case 2:
				DeleteService d1= new DeleteServiceImple();
				d1.deleteEmployee();
				break;
				
			case 3:
				FetchService f1=new FetchServiceImple();
				f1.fetchEmployee();
				break;
				
			case 4:
				UpdateService u1 = new UpdateServiceImple();
				u1.updateEmployee();
				break;
			}
			
		}
}
