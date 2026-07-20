package function;

import java.util.Scanner;
public class Ncr {

	public static int factorial(int n) {
		int ans = 1;
		for(int i=1;i<=n;i++) {
			ans = ans * i;	
		}
		return ans;
	}
	public static void main(String[] args) {
		Scanner p = new Scanner(System.in);
		int n = p.nextInt();
		int r = p.nextInt();
		int i;
		int num=factorial(n);
		int den1 = factorial(r);
		int den2 = factorial(n-r);
		int  k;
		
//		for(i=1;i<=n;i++) {
//			num = num * i;
//		}
//		for(i=1;i<=r;i++) {
//			den1 = den1 * i;
//		}
//		for(i=1;i<=n-r;i++) {
//			den2 = den2 * i;
//		}	
		k = num / (den1*den2); 
		System.out.println(k);
		}

}
