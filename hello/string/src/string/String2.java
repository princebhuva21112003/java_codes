// string in java was inmutable we can not change string but we add in string 
package string;

public class String2 {
	
	public static void print(String s) {
//		print for one word in each line
		for(int i = 0; i < s.length()-1;i++) {
			System.out.println(s.charAt(i));
		}
	}
	
	public static void printprefix(String str) {
		for(int i=0;i< str.length();i++) {
			System.out.println(str.substring(0,i+1));
		}
	}
	
	public static void main(String[] args) {
		
//		int[] arr1 = {1,2,3,4,5};
////		int[] arr2 = {1,2,3,4,5}; if we print this than its show unequel
//		int[] arr2 = arr1;
//		
//		if(arr1 == arr2) {
//			System.out.println("equal");
//		}else {
//			System.out.println("unequal");
//		}
		
		String str = "abcdefg";
		printprefix(str);
//		String str1 = "abc";
//		String str2 = "abc";
//		
//		if(str1 == str2) {
//			System.out.println("equal");
//		}else {
//			System.out.println("unequal");
//		}
		
//		String str = "mynameisprince";
//		str = "abc";
//		print(str);		//--> its give second string
//		str = str + "def";
//		System.out.print(str);    //its change string
//		System.out.println(str.concat("ghi"));
//		System.out.println(str);		


		

	}

}
