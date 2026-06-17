package google.chrome.serviceimple;

import java.io.IOException;
import java.security.PrivateKey;
import java.sql.SQLException;
import java.sql.Statement;

import google.chrome.dbconnection.Dbconnection;
import google.chrome.service.DeleteService;

public class DeleteServiceImple implements DeleteService {

	private final static String delete ="delete from student where id=101";
	@Override
	public void deleteStudent() throws SQLException, IOException {
	
		 Statement s1 = Dbconnection.dbConnection().createStatement();
		 s1.executeUpdate(delete);
		 System.out.println("Data Deleted");
	}
		
}
