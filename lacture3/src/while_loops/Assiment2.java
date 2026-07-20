package while_loops;

import java.util.Scanner;

public class Assiment2 {

	public static void main(String[] args) {
		Scanner p = new Scanner(System.in);
		int a = p.nextInt();
		int b = p.nextInt();
		
		for(int i=2;i<b;i++) {
			a = a *a;
		}
		System.out.println(a);
	}

}
