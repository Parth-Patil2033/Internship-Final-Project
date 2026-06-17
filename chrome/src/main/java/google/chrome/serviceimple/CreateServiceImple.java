package google.chrome.serviceimple;
import java.io.IOException;
import java.sql.SQLException;
import java.sql.Statement;
import google.chrome.dbconnection.Dbconnection;
import google.chrome.service.CreateService;

public class CreateServiceImple implements CreateService{
	
	private final static String insert="insert into student"+"(id,name,city) values(101,'Parth','Karad')";
	@Override
	public void addStudent() throws SQLException, IOException {
		Statement st = Dbconnection.dbConnection().createStatement();
		st.executeUpdate(insert);
		System.out.println("Data Inserted");
		
	}

}
