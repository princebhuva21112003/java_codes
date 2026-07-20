package ifelse;

import java.util.Scanner;

public class Largeofthree {

	public static void main(String[] args) {
			Scanner p = new Scanner(System.in);
			int i = p.nextInt();
			int j = p.nextInt();
			int k = p.nextInt();
		if(i>=j && i>=k) {
			System.out.println(i);
		}
		else if(j>i && j>k){
    		System.out.println(j);
		}
		else {
			System.out.println(k);
		}
	}

}
