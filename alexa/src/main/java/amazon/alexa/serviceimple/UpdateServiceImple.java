package amazon.alexa.serviceimple;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import amazon.alexa.dbconnection.Dbconnection;
import amazon.alexa.service.UpdateService;

public class UpdateServiceImple implements UpdateService{
    private final static String update="UPDATE employee SET name=?,city=? WHERE id=?";
	@Override
	public void updateEmployee() throws SQLException, IOException {
		Scanner sc= new Scanner(System.in);
		System.out.println("update Employee Id:");
		int id=sc.nextInt();
		System.out.println("update Employee Name:");
		String name=sc.next();
		System.out.println("update Employee City:");
		String city=sc.next();
		
		PreparedStatement p1= Dbconnection.dbconnection().prepareStatement(update);
	    p1.setString(1, name);
	    p1.setString(2, city);
	    p1.setInt(3, id);
	    p1.executeUpdate();
	}

}
