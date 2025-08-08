package Student_details;

import java.sql.*;


public class DB_connect {
	
	public static Connection getConnection() throws SQLException{
		
		String url="jdbc:mysql://localhost:3306/student_db";
		String username="root";
		String password="";
		
		return DriverManager.getConnection(url,username,password);
	}
}