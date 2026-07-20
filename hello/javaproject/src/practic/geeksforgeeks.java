package practic;

import java.util.Scanner;

public class geeksforgeeks {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int n = s.nextInt();
		int a[] = {2,5,4,3,5,76};
		
		for(int i=0;i<a.length;i++) {
			if(a[i]==n) {
				System.out.print(i);
			}
		}
		
	
	}
}
