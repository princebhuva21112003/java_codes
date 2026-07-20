package while_loops;

import java.util.Scanner;

public class Sumeven{

	public static void main(String[] args) {
			Scanner p = new Scanner(System.in);
			int i = p.nextInt();
			int n=0;
			int sum = 0;
			while(n<=i){
				if((n%2)==0) {
					sum = n+sum;
				}
			}
			System.out.println(sum);
	}

}
