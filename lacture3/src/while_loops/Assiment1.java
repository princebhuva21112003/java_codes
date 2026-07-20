package while_loops;

import java.util.Scanner;

public class Assiment1{

	public static void main(String[] args) {
		
		Scanner p = new Scanner(System.in);
			int j;
		System.out.print("enter your basic slary");
        int b = p.nextInt();
        System.out.println("enter greade like A B and C");
        String g = p.next();
        float hra =(float)(b * 0.2);
        float da =(float)(b * 0.5);
        float pf =(float)(b * 0.11);
        if(g == "A") {
        	j = 1100;
        }
        else if(g == "B") {
        	j = 1500;
        }
        else {
        	j=1300;
        }
        float ts = b + hra +da+j-pf;
        System.out.println(ts);
	}

}
