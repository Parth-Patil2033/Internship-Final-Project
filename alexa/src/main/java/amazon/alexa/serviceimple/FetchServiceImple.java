package amazon.alexa.serviceimple;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


import amazon.alexa.dbconnection.Dbconnection;
import amazon.alexa.service.FetchService;

public class FetchServiceImple implements FetchService{
	private static final String fetch="select id,name,city from employee";
	@Override
	public void fetchEmployee() throws SQLException, IOException {
		
		PreparedStatement p1=Dbconnection.dbconnection().prepareStatement(fetch);
		
		ResultSet rs=p1.executeQuery(fetch);
		while(rs.next())
		{
			System.out.println(rs.getInt(1)+ " " +rs.getString(2)+ " " +rs.getString(3));
			
		}
	}


}
