package google.chrome.serviceimple;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.Statement;

import google.chrome.dbconnection.Dbconnection;
import google.chrome.service.UpdateService;

public class UpdateServiceImple implements UpdateService{

	private static final String update ="update student set name='Aryan'"+"where id=101";
	
	@Override
	public void UpdateStudent() throws SQLException, IOException {
			
		Statement s1 = Dbconnection.dbConnection().createStatement();
		s1.executeUpdate(update);
		
		System.out.println("Data sucessfully Updated");
	}

}
