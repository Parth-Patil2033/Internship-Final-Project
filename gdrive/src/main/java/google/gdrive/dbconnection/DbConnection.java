package google.gdrive.dbconnection;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DbConnection {
	
	public static void main(String[] args) throws SQLException, IOException {
		getConnection();
	}
	public DbConnection() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public static Connection getConnection() throws SQLException, IOException 
	{
		
		File f1 =new File("C:\\Users\\Parth\\eclipse-workspace\\gdrive\\src\\main\\resources\\db.properties"); //configuration file should be in small letters
		FileInputStream f2 = new FileInputStream(f1);
		Properties p1 = new Properties();
		p1.load(f2);
		
		 final String user=p1.getProperty("user1");
		 final String password=p1.getProperty("password1");
		 final String url=p1.getProperty("url1");
		 System.out.println(user);
		 System.out.println(password);
		 System.out.println(url);
		 
		 //url1=jdbc:mysql://127.0.0.1:3306/satara
		 //or
		 //url1=jdbc:mysql://localhost:3306/satara
		 //127.0.0.1:3306 & localhost:3306 both are same and it is written in src/main/resources - db.properties
		try(Connection connection=DriverManager.getConnection(url, user, password))
		{
			return connection;
		}
		
		
	}
}
