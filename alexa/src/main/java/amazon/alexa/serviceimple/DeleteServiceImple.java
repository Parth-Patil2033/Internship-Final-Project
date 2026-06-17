package amazon.alexa.serviceimple;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import amazon.alexa.dbconnection.Dbconnection;
import amazon.alexa.service.DeleteService;

public class DeleteServiceImple implements DeleteService{

	private final static String delete="DELETE FROM employee WHERE id = ?";
	
	@Override
	public void deleteEmployee() throws SQLException, IOException {
		
	 Scanner sc= new Scanner(System.in);
	 
		System.out.println("Enter Employee ID to be Deleted: ");
		int id = sc.nextInt();
		System.out.println("Enter Employee Name to be Deleted: ");
		String name = sc.next();
		System.out.println("Enter Employee City to be Deleted: ");
		String city = sc.next();
		
		PreparedStatement p1= Dbconnection.dbconnection().prepareStatement(delete);
		p1.setInt(1, id);
		p1.executeUpdate();
	}	

}
