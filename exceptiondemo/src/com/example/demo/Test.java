ypackage com.example.demo;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Test {
	
	public static void main(String[] args) {
		Scanner s1=new Scanner(System.in);
		try {
		System.out.println("Enter Id of Employee: ");
		int id=s1.nextInt();
		
		System.out.println("Enter Name of Employee: ");
		String name=s1.next();
		
		System.out.println("Enter the Salary of Employee: ");
		float salary=s1.nextFloat();
		
		System.out.println("Id id"+id);
		System.out.println("Name is:"+name);
		System.out.println("salary is:"+salary);
		}
		//we cannot write any kind of business logic in between the try () and catch() block.
		catch(InputMismatchException e) {
			System.out.println("Please Enter Proper Input");
		}
		//we cannot write any kind of business logic in between the catch () and catch() block.
		//catch(Exception e) It is a generic block which handle all exception & it is write in the last.
		catch(Exception e) {   
			System.out.println("This will handle all exception");
		}
		
	}

}
