package generics;

public class Genericfunc {

	public static<T> void printArray(T a[]) {
		for (int i = 0 ;i<a.length;i++) {
			System.out.println(a[i]);
			System.out.println(" ");
		}
		System.out.println();
	}
	
	public static void main(String[] args) {
		Integer a[] = new Integer[10];
		for(int i = 0 ; i<10;i++) {
			a[i] = i+1;
		}
//		printArry(a);
		String s[] = new String[10];
		for(int i = 0 ; i<10;i++) {
			s[i] = "abc";
		}
		
//		printArry(s);
	}

}
