package google.chrome.serviceimple;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import google.chrome.dbconnection.Dbconnection;
import google.chrome.service.FetchService;

public class FetchServiceImple implements FetchService {

	private final static String fetch="select id,name,city from student";
	//Specific columns
	@Override
	public void fetchStudent() throws SQLException, IOException {
		Statement s1=Dbconnection.dbConnection().createStatement();
		ResultSet rs=s1.executeQuery(fetch);
		while(rs.next())
		{
			System.out.println(rs.getInt(1)+ " " +rs.getString(2)+ " " +rs.getString(3));
			
		}
	}

}
