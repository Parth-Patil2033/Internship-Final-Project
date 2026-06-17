package google.aimode.serviceimple;

import java.io.IOException;
import java.security.interfaces.RSAKey;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import google.aimode.dbconnection.Dbconnection;
import google.aimode.entity.Employee;
import google.aimode.service.EmployeeVerify;

public class EmployeeVerifyImple implements EmployeeVerify {
	Employee e1 = new Employee();
	private final static String insert="insert into tblEmployee(name ,city,salary,mailid)"+"values(?,?,?,?)";
	private final static String fetch="Select mailid from tblEmployee"; 
	
	@Override
	public void verifyEmployee() throws SQLException, IOException {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Name: ");
		e1.setName(sc.next());
		System.out.println("Enter City: ");
		e1.setCity(sc.next());
		System.out.println("Enter salary: ");
		e1.setSalary(sc.nextFloat());
		System.out.println("Enter MailId");
		String mailid=sc.next();
		e1.setMailid(mailid);
		
		PreparedStatement ps= Dbconnection.dbConnection().prepareStatement(insert);
		PreparedStatement ps1=Dbconnection.dbConnection().prepareStatement(fetch);
		Statement st=Dbconnection.dbConnection().createStatement();
		ResultSet rs=ps1.executeQuery(fetch);
		while(rs.next())
		{
			if(mailid.equals(rs.getString(1))) {
				System.out.println("Entered MailID is Already available please Enter valid mailid");
			}
			
			else {
				ps.setString(1,e1.getName());
				ps.setString(2, e1.getCity());
				ps.setFloat(3, e1.getSalary());
				ps.setString(4, e1.getMailid());
				
				ps.executeUpdate();
				System.out.println("Data Inserted");
				
			}
		}
		
	}

}
