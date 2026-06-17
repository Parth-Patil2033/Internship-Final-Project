package amazon.alexa.dbconnection;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Dbconnection {

	public Dbconnection() {
		super();
		// TODO Auto-generated constructor stub
	}

		public static Connection dbconnection() throws IOException, SQLException
		{
			File f1 = new File("C:\\Users\\Parth\\eclipse-workspace\\alexa\\src\\main\\resources\\db.properties");
			FileInputStream f2= new FileInputStream(f1);
			Properties p1= new Properties();
			p1.load(f2);
			
			final String user=p1.getProperty("user");
			final String password=p1.getProperty("password");
			final String url=p1.getProperty("url");
			
			Connection connection=DriverManager.getConnection(url,user,password);
			System.out.println("Connection Established");
			return connection;
			
		}
}
