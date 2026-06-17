package openai.chatgpt.serviceimple;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import openai.chatgpt.dbconnection.Dbconnection;
import openai.chatgpt.entity.Employee;
import openai.chatgpt.service.UpdateService;

public class UpdateServiceImple implements UpdateService{
	Employee e1= new Employee();
    private final static String update="UPDATE tblEmployee SET name=?,dept=? Where id=?";
	@Override
	public void updateEmployee() throws SQLException, IOException {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Name: ");
		e1.setName(sc.next());
		System.out.println("Enter city: ");
		e1.setDept(sc.next());
		System.out.println("Enter ID: ");
		e1.setId(sc.nextInt());
		
		PreparedStatement ps = Dbconnection.dbconnection().prepareStatement(update);
		ps.setString(1, e1.getName());
		ps.setString(2, e1.getDept());
		ps.setInt(3, e1.getId());
		
		ps.executeUpdate();
		
		System.out.println("Data Updated Successfully");
		
	}

}
