package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class PreparedDemo {
	
	Connection connection = null;
	PreparedStatement pstm = null;
	
	private static final String URL = "jdbc:mysql://localhost:4306/student1";
	private static final String USERNAME = "root";
	private static final String PASSWORD = "";
	private static String query = "";
//	public PreparedDemo() {
//		try {
//			connection = DriverManager.getConnection(URL,USERNAME,PASSWORD);
//			pstm = connection.prepareStatement(query);
//			System.out.print("connection Established");
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//	}
	
	boolean createStudent() {
		
		query = "INSERT INTO student2(enrollmentno,name,phoneno) values (?,?,?)";

		try {
			connection = DriverManager.getConnection(URL,USERNAME,PASSWORD);
			pstm = connection.prepareStatement(query);
			pstm.setString(1, "12102080601109");
			pstm.setString(2, "kjh");
			pstm.setString(3,"180854");
			pstm.executeUpdate();
			System.out.print("value is inserted");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return true;
	}
	
boolean createStudentbyuser(String en,String name,String phoneno) {
		
		query = "INSERT INTO student2(enrollmentno,name,phoneno) values (?,?,?)";

		try {
			connection = DriverManager.getConnection(URL,USERNAME,PASSWORD);
			pstm = connection.prepareStatement(query);
			pstm.setString(1, en);
			pstm.setString(2, name);
			pstm.setString(3,phoneno);
			pstm.executeUpdate();
			System.out.print("value is inserted");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return true;
	}

void getAllStudent() {
	query = "SELECT * FROM student2";
	
	try {
		connection = DriverManager.getConnection(URL,USERNAME,PASSWORD);
		pstm = connection.prepareStatement(query);
		ResultSet rs=pstm.executeQuery(query);
		while (rs.next()) {
		    String studentEnrollment = rs.getString("enrollmentno");
		    String studentName = rs.getString("name");
		    String studentphone = rs.getString("phoneno");

		    System.out.println("Student ID: " + studentEnrollment);
		    System.out.println("Student Name: " + studentName);
		    System.out.println("Student phone: " + studentphone);
		}
		
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}

void onestudent(String enrollmentno) {
query = "SELECT * FROM student2 WHERE enrollmentno = ?" ;
		
		try {
			Connection connection = DriverManager.getConnection(URL,USERNAME,PASSWORD);
			PreparedStatement statement = connection.prepareStatement(query);
			
			statement.setString(1, enrollmentno);
			ResultSet resultSet = statement.executeQuery();
			while (resultSet.next()) {
			    // Retrieve data from the current row
			     String enrollment = resultSet.getString("enrollmentno");
			     String name = resultSet.getString("name");
			     String phoneno= resultSet.getString("phoneno");
			     System.out.println("enorollment no "+enrollment);
			     System.out.println("name " +name);
			     System.out.println("phone no "+phoneno);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
		
}
