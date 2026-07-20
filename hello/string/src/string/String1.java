package string;

public class String1 {
	
	public static void print(String s) {
//		print for one word in each line
		for(int i = 0; i < s.length()-1;i++) {
			System.out.println(s.charAt(i));
		}
	}
	
	public static void main(String[] args) {
//		char a = 'b';
//		String str = "mynameis prince";
//		print(str);
//		System.out.println(str.charAt(2));
//		System.out.print(str[1])    ----->its not right way
//		System.out.println(str.length());
//		System.out.println(str.substring(0,15));
//		System.out.println(str.substring(5));    // ----->its read start to end
//		System.out.println(str.substring(0));
//		System.out.println(str.repeat(5));    // --------->its repet string 5 time
//		System.out.println(str.substring(str.length()));   ----->its not worked it show a empty string
//		String temp = str.substring(str.length());
//		System.out.println(temp.length());
//		System.out.println(str.substring(1,1));
//		System.out.println(str.contains("myname"));
		String a = "123";
		   String b = "";
		    
		   for(int i = 0;i<a.length();i++){
		    int c = a.charAt(i) - '0';
		    b = c + b;
		    if(c == 3){
		       b = b.substring(1);
		    }
		    
		   }
		    System.out.println(a.substring(1));

	}

}
