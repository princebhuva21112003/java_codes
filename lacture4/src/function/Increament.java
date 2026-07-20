// its returning 10

//package function;
//
//public class Increament {
//	public static void increment(int n) {
//		n = n + 1; 
//	}
//	public static void main(String[] args) {
//		int a=10;
//		increment(a);   //its called pass by value
//		System.out.println(a);
//	}
//}

//its increment value by 1
package function;

public class Increament {
	public static int increment(int n) {   //change void to int
		n = n + 1; 
		return n;   		//add return
	}
	public static void main(String[] args) {
		int a=10;
		int b;
		b=increment(a);   
		System.out.println(b);
	}
}
