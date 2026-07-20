package practic;
import java.math.BigInteger;
import java.util.Scanner;
public class Practice1 {

	public static void main(String[] args) {
		System.out.println("my name is prince");
		Scanner sc = new Scanner(System.in);
//		int i = a.nextInt();
//		float j = a.nextFloat();
//		System.out.println(i + "i");
//		System.out.println(j);
		String A=sc.next();
        String B=sc.next();
        int c = A.length() + B.length();
        System.out.println(c);
        if(A.length() > B.length()){
            System.out.println("no");
        }
        System.out.println(A + " " + B);
//        for big number
//        Scanner p = new Scanner(System.in);
//        BigInteger a =p.nextBigInteger();
//        BigInteger b = p.nextBigInteger();
//          System.out.println(a.add(b));
//          System.out.println(a.multiply(b));
        

	}

}
