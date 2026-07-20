package jdbc;
import java.sql.*;
public class main {

	public static void main(String[] args) {
//		student st = new student();
//		st.createStudent();
//		st.createStudentbyuser("jjthomsan", "jjthomsan@gmail.com", "122334", 34);
//		st.getAllStudent();
//		st.onestudent("prince");
//		st.editStudent("prince", "aldkjf","12232",34);
//		st.deletestudent("princ");
		

		
//		prepared statement
		PreparedDemo pd  = new PreparedDemo();
//		pd.createStudent();
//		pd.createStudentbyuser("12102080601101", "239483220", "234254545");
//		pd.getAllStudent();
		pd.onestudent("12102080601105");
		
		
	}
	
}
