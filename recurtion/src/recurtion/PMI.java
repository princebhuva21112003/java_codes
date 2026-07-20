package recurtion;

public class PMI {
	public static int sum(int n) {
		if(n == 1) {
			return 1;
		}
		return n + sum(n-1);
	}
		public static void main(String[] args) {
		
		int n=2;
		int a = sum(n);
		System.out.println(a);
	}

}
