// Write a program to input an integer N and print the sum of all its even digits and sum of all its odd digits separately. 
package while_loops;

import java.util.Scanner;

public class Assiment {

	public static void main(String[] args) {
		Scanner p =new Scanner(System.in);
		System.out.println("enter integer");
		int n = p.nextInt();
		int osum = 0;
		int esum = 0;
		while(n>0) {
			int digit = n%10;
			if(digit % 2 == 0) {
				esum = esum + digit;
			}
			else {
				osum = osum + digit;
			}
			n = n/10;
		}
		System.out.println(esum);
		System.out.println(osum);
	}

}
