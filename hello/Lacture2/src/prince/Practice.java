package prince;

import java.util.Arrays;
import java.util.Scanner;

public class Practice {

	public static void main(String[] args) {
//		Scanner pb = new Scanner(System.in);
//		int i = pb.nextInt();
//		int j = pb.nextInt();
//		System.out.println(i+j);
		
		int a[] = {25,64,9,4,100};
		System.out.println(pickGifts(a,4));
		
	}
	
	public static long pickGifts(int[] gifts, int k) {
		int m = 1;
        while(m<=k){
            Arrays.sort(gifts);
            double R = Math.sqrt(gifts.length-1);
            int value = (int)R;
            gifts[gifts.length-1] = value;
            m++;
        }
        long sum = 0;
        for(int i = 0;i<=gifts.length-1;i++){
            sum = sum +gifts[i] ;
        }
        return sum;
    }

}
