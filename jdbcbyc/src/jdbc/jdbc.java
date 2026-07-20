package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class jdbc {

	static final String URL = "jdbc:mysql://localhost:4306/student1";  //database name
	
	public static void main(String[] args) {
		
		Connection connection;
		try {
			connection = DriverManager.getConnection(URL,"root","");
			Statement statement = connection.createStatement();
			statement.execute("INSERT INTO student values('prince','bjkl','12345',12)");
			System.out.print("record Inserted");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	

	}

}
