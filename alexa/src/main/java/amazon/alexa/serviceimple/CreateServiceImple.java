package amazon.alexa.serviceimple;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import amazon.alexa.dbconnection.Dbconnection;
import amazon.alexa.service.CreateService;

public class CreateServiceImple implements CreateService{

	private final static String insert="insert into employee (id, name,city)"+"values(?,?,?)";
	@Override
	public void addEmployee() throws SQLException, IOException {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Employee Id:");
		int id=sc.nextInt();
		System.out.println("Enter Employee Name:");
		String name=sc.next();
		System.out.println("Enter Employee City:");
		String city=sc.next();
		
		PreparedStatement p1=Dbconnection.dbconnection().prepareStatement(insert);
		p1.setInt(1, id);
		p1.setString(2, name);
		p1.setString(3, city);
		p1.executeUpdate();
	}

}
