package xpattern;

import java.util.Scanner;

public class Triangle3{

	public static void main(String[] args) {
			int n=4;
			int i,j;
			int Startingnum=1;
			for(i=1;i<=n;i++) {
				
				for(j=1;j<=i;j++) {
					
					System.out.print(Startingnum);
					Startingnum++;
				}
				System.out.println("");
			}
	}

}
