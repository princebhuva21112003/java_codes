package while_loops;

import java.util.Scanner;

public class Assiment3 {

	public static void main(String[] args) {
		Scanner p = new Scanner(System.in);
		int a = p.nextInt();
		int y=0;
		for(int i=1;i<=a+y;i++) {
			int j = 3*i +2;
			if(j % 4 !=0) {
			System.out.print(j + " ");
			}
			else {
				y++;
			}
		}
		
	}

}