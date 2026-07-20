package practic;

import java.util.Scanner;

public class Practice1{
	
	public static int linearsearch(int[] input,int element) {
//		int c=0;
		for(int i=0;i<input.length-1;i++) {
			if(element==input[i]) {
//				c = i;
				return i;
			}
		}
		return -1;
	}
	
	public static void main(String[] args) {
		Scanner pb = new Scanner(System.in);
//		System.out.println("enter number you want to enter");
//		int a = pb.nextInt();
//		int arr[] = new int[a];
//		for(int i=0;i<a;i++) {
//		
//			arr[i] = pb.nextInt();
//		}
//		System.out.print("enter number you want to check");
//		int b = pb.nextInt();
//		int c=0;
//		for(int i=0;i<a;i++) {
//			if(b==arr[i]) {
//				c = i;
//			}
//		}
//		System.out.println(c);
		int arr[] = {1,2,3,4,5,6};
		int key = 4;
		int cc = linearsearch(arr,key);
		System.out.print(cc);
		
	}
}

