package while_loops;

import java.util.Scanner;

public class Pattern2{

	public static void main(String[] args) {
			int n;
			int i , j , val=1;
			for(i=1;i<=4;i++) {
				for(j=1;j<=i;j++) {
					System.out.print(val);
					val = val + 1;
				}
				System.out.println("");
			}
	}

}
