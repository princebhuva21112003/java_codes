package breackcontinue;

import java.util.Scanner;
public class Breackdemo {
	public static void main(String[] args) {
		Scanner a = new Scanner(System.in);
		int n = a.nextInt();
		for(int d= 2;d<n;d++) {
//			divided = true;
		}
		
		int d = 2;
		boolean divided = false;
		while(d<n) {
			if(n%d == 0) {
				divided = true;
				break;
			}
			d=d+1;
		}
		if(divided) {
			System.out.println("Not prime");
		}else {
			System.out.println("prime");
		}
	}
}
