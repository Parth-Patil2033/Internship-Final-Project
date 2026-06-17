package demo.jdbc.dbconnection;

import java.sql.DriverManager;

public class Connection {
		
	public static Connection dbcon()
	{	
		String url="jdbc:mysql://localhost/3306/"
		Connection connection = DriverManager.getConnection(url, user, password);
	}
}
