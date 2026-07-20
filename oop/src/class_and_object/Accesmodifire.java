package class_and_object;
import java.util.Scanner;
public class Accesmodifire {
	public String name;
	private int rollnumber;
	
	public Accesmodifire(String n,int rn) {
//		System.out.println(this);
		Scanner p = new Scanner(System.in);
		name = n;
		rollnumber  = rn;
		String name = p.nextLine();
		int rollnumber = p.nextInt();
		
	}
}
	