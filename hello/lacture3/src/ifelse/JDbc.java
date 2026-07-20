package ifelse;

import java.sql.*;

public class JDbc {

	public static void main(String[] args) throws Exception {
		
		String url = "jdbc:mysql://localhost:3306/abc";
		String uname = "root";
		String pass = "";
		String Qery = "select sname from student where rollno=2";
		
		
		Class.forName("com.mysql.jdbc.Driver");
		Connection con = DriverManager.getConnection(url,uname,pass);
		Statement st = con.createStatement();
		st.executeQuery(Qery);
		ResultSet rs = st.executeQuery(Qery);
		
		rs.next();
		String name = rs.getString("sname");
		System.out.print(name);
		st.close();
		con.close();
		
	}

}
