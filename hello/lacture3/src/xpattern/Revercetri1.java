package xpattern;

import java.util.Scanner;

public class Revercetri1{

	public static void main(String[] args) {
			Scanner p = new Scanner(System.in);
			int i;
			int j;
			int k;
			int n;
			for(i=1;i<=4;i++) {
				for(j=4;j>i;j--) {
					System.out.print(" ");
				}
				int b=1;
				for(k=1;k<=i;k++) {
					System.out.print(b);
					b++;
				}
				int d=i-1;
				for(k=1;k<=i-1;k++) {
					System.out.print(d);
					d--;
				}
				System.out.println();
			}
	}

}

