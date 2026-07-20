package arryassiment;
import java.util.Scanner;
public class First {
	
	public static int largestInArray(int input[]) {
		int max = 0;
		for(int j = 0 ;j < input.length;j++){
			for(int i=0;i<j;i++) {
				if(input[i]==input[i+1]) {
					max=input[i] ;
				}
				
			}
			
		}
		return max;
		
	}
	public static int[] takeInput() {
		Scanner p = new Scanner(System.in);
		int size = p.nextInt();
		int input[] = new int[size];
		for(int i = 0 ; i<size; i++) {
			input[i] = p.nextInt();
		}
		return input;
	}
	public static void print(int input[]) {
		int size = input.length;
		for(int i = 0 ; i<size; i++) {
			System.out.print(input[i] + " ");
		}
		System.out.println();
		
	}
	
	public static void main(String[] args) {
		Scanner p= new Scanner(System.in);
		System.out.println("enter your number to you want it repeat");
		int a=p.nextInt();
		for(int i=1;i<=a;i++) {
			System.out.println("enter your number you want to enter in arry ");
			int[] arr=takeInput();
			int n =largestInArray(arr);
			System.out.println(n);
		}
	}
	}


