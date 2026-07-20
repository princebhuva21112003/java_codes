package prince;

import java.util.Scanner;

public class Addnum {

	public static void main(String[] args) {
		
		Scanner pb = new Scanner(System.in);
//		but we can not take char like this
		// this is for char
		String str = "abcd";
//		System.out.println(str);
//  this is for input of char
		String s = pb.nextLine();
//	one more method to print string
//		String s = pb.next();  this is use for only not space charectors
		System.out.println(s);
//	if you want only char not string
		char j = str.charAt(0);
		int a = pb.nextInt();
		int b = pb.nextInt();
		
		long c=pb.nextLong();
		
		double d=pb.nextDouble();
		
		float f = pb.nextFloat();

		
		System.out.println(a+b);

	}

}
