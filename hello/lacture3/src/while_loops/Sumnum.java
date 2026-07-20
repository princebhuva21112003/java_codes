package while_loops;

import java.util.Scanner;

public class Sumnum{

	public static void main(String[] args) {
			Scanner p = new Scanner(System.in);
			int i = p.nextInt();
			int n=0;
			int sum=0;
			while(n<=i){
				sum = n + sum;
				n=n+1;
			}
			System.out.println(sum);
	}

}
