package while_loops;

import java.util.Scanner;

public class Pattern3{

	public static void main(String[] args) {
			int n;
			int i , j , val=1,space = 1;
			for(i=1;i<=4;i++) {
				for(space=1;space<=4-i;space++) {
					System.out.print(" ");
				}
				for(j=1;j<=i;j++) {
					System.out.print(val);
				}
				System.out.print("");
				
				
			}
	}

}
