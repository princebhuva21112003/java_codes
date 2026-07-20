package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class student {

	Connection connection = null;
	Statement statement = null;
	
	private static final String URL = "jdbc:mysql://localhost:4306/student1";
	private static final String USERNAME = "root";
	private static final String PASSWORD = "";
	
	private String query = "";
	
	public student() {
		try {
			connection = DriverManager.getConnection(URL,USERNAME,PASSWORD);
			statement = connection.createStatement();
			System.out.print("connection Established");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	boolean createStudent() {
		query = "INSERT INTO student values('pric','bjk','2345',2)";
		try {
			statement.execute(query);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return true;
	}
	boolean createStudentbyuser(String a,String b ,String c,int d) {
		query = "INSERT INTO student(name,email,phoneno,age) VALUES ('" + a + "', '" + b + "', '" + c + "','" + d + "')";
		try {
			statement.execute(query);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return true;
	}
	
	void getAllStudent() {
		query = "SELECT * FROM student";
		
		try {
			ResultSet rs=statement.executeQuery(query);
			while (rs.next()) {
			    String studentEmail = rs.getString("email");
			    String studentName = rs.getString("name");
			    // Retrieve other student attributes as needed

			    System.out.println("Student ID: " + studentEmail);
			    System.out.println("Student Name: " + studentName);
			    // Display other student attributes
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	void onestudent(String name) {
query = "SELECT * FROM student WHERE name = '"+name+"'" ;
		
		try {
			ResultSet rs=statement.executeQuery(query);
			if(rs.next()) {
				System.out.println(rs.getString(1));
			}else {
				System.out.print("user not found");
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	boolean editStudent(String name,String email,String phoneno,int age){
		String updateQuery = "UPDATE student SET name = '" + name + "', email = '" + email + "',phoneno = '"+phoneno+"',age ='"+age+"' WHERE name = '" + name + "'";

		try {
			int rowsAffected = statement.executeUpdate(updateQuery);
			return true;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
	
	boolean deletestudent(String name) {
		String updateQuery = "DELETE FROM student WHERE name = '"+name+"'";

		try {
			int rowsAffected = statement.executeUpdate(updateQuery);
			return true;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
	
}
