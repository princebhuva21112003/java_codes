package xpattern;

import java.util.Scanner;

public class Char2{

	public static void main(String[] args) {
			int n=4;
			int i,j;
			for(i=1;i<=n;i++) {
				int Startingnum='A'+i-1;
				for(j=1;j<=n;j++) {
					System.out.print((char)(Startingnum));
					Startingnum++;
				}
				System.out.println("");
			}
	}

}
