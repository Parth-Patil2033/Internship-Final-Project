package openai.chatgpt.serviceimple;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import openai.chatgpt.dbconnection.Dbconnection;
import openai.chatgpt.entity.Employee;
import openai.chatgpt.service.DeleteService;

public class DeleteServiceImple implements DeleteService{
	Employee e1=new Employee();
	private final static String delete="DELETE FROM tblEmployee WHERE id=?";
	@Override
	public void deleteEmployee() throws SQLException, IOException {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter ID: ");
		e1.setId(sc.nextInt());
		
		PreparedStatement ps= Dbconnection.dbconnection().prepareStatement(delete);
		ps.setInt(1, e1.getId());
		
		ps.executeUpdate();
		
		System.out.println("Data Deleted Sucessfully");
	}
	
}
