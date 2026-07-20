package arry;

import java.util.Scanner;

public class Arrylearn2 {
	
	public static int largestInArray(int input[]) {
		int max = Integer.MIN_VALUE;
		for(int i = 0 ;i < input.length;i++){
			if(input[i]>max) {
				max = input[i];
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
		int arr[] = takeInput();
		print(arr);
		int  largest = largestInArray(arr);
		System.out.println(largest + "largest");
	}

}
