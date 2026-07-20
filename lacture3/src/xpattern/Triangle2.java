package xpattern;

import java.util.Scanner;

public class Triangle2{

	public static void main(String[] args) {
			int n=4;
			int i,j;
			for(i=1;i<=n;i++) {
				int Startingnum=i;
				for(j=1;j<=i;j++) {
					System.out.print(Startingnum);
					Startingnum++;
				}
				System.out.println("");
			}
	}

}
