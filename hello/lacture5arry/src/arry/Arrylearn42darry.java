package arry;

import java.util.Scanner;

public class Arrylearn42darry {
	
	public static int[][] takeInput(){
		Scanner s = new Scanner(System.in);
		System.out.println("enter number of rows");
		int rows = s.nextInt();
		System.out.println("enter number of colum");
		int cols = s.nextInt();
		int input[][] = new int[rows][cols];
		for(int i = 0;i < rows; i++) {
			for(int j =0;j<cols;j++) {
				System.out.println("enter element at " + i + " row " + j + " collumn");
				input[i][j] = s.nextInt();
			}
		}
		return input;
}
	public static int largestColsum(int input[][]) {
		int largest = Integer.MIN_VALUE;
		int rows = input.length;
		int cols = input[0].length;
		for(int j=0 ;j< cols;j++) {
			int sum=0;
			for(int i =0;i < rows;i++) {
				sum = sum + input[i][j];
			}
			if(sum > largest) {
				largest = sum;
			}
		}
		return largest;
	}

		public static void print(int[][] input) {
			int rows = input.length;
			int cols = input[0].length;
			for(int i = 0;i < rows; i++) {
				for(int j =0;j<cols;j++) {
					System.out.print(input[i][j] + " ");
				}
				System.out.println();
			}	
		}
	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//				int arr2d[][] = new int[3][4];
//				System.out.println(arr2d[1][2]);
//				arr2d[2][0]=15;
//				System.out.println(arr2d[2][0]);
////				also we write a arryin 2d like this
//				int arr2[][] = {{1,2,3},{4,5,6}};
		
		int input[][]=takeInput();
		
		print(input);
		System.out.println("Largest col sum " + largestColsum(input));
	}

}
