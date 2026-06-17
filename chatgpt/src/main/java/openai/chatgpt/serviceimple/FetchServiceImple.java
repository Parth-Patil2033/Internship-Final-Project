package openai.chatgpt.serviceimple;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import openai.chatgpt.dbconnection.Dbconnection;
import openai.chatgpt.service.FetchService;

public class FetchServiceImple implements FetchService{
	private final static String fetch="select id, name,dept,salary from tblEmployee";
	@Override
	public void fetchEmployee() throws SQLException, IOException {
		
		PreparedStatement ps=Dbconnection.dbconnection().prepareStatement(fetch);
		
		ResultSet rs = ps.executeQuery(fetch);
		while(rs.next()) {
			System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4));
		}
	}

}
