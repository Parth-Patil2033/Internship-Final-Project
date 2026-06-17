package openai.chatgpt.serviceimple;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import openai.chatgpt.dbconnection.Dbconnection;
import openai.chatgpt.entity.Employee;
import openai.chatgpt.service.CreateService;

public class CreateServiceImple implements CreateService{
	Employee e1=new Employee();
	private final static String insert="insert into tblEmployee(id,name,city,dept,salary)"+"Values(?,?,?,?,?)";
	@Override
	public void addEmployee() throws SQLException, IOException {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter ID: ");
		e1.setId(sc.nextInt());
		System.out.println("Enter Name: ");
		e1.setName(sc.next());
		System.out.println("Enter dept: ");
		e1.setDept(sc.next());
		System.out.println("Enter salary: ");
		e1.setSalary(sc.nextInt());
		
		PreparedStatement ps=Dbconnection.dbconnection().prepareStatement(insert);
		
		ps.setInt(1, e1.getId());
		ps.setString(2, e1.getName());
		ps.setString(4, e1.getDept());
		ps.setInt(5, e1.getSalary());
		ps.executeUpdate();
		
		System.out.println("Data Added Sucessfully");
		
		
	}

}
