package serching;

import java.util.Scanner;

public class Linearserch {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("enter how many values you want");
	int n = sc.nextInt();
	int[] arr = new int[n];
	System.out.println("Enter " +n+"values:");
	for(int i=0;i<arr.length;i++) {
		arr[i]=sc.nextInt();}
//		aplie a linear serch
		System.out.println("Enter element you want search?");
		int target = sc.nextInt();
		int position = -1;
		for(int i = 0 ;i<arr.length;i++) {
			if(arr[i] == target) { 
				position = i;
				break;
			}
			}
		if(position!=-1) {
			System.out.println(target + " found! atr position " + (position+1) );
		}
		else {
			System.out.println("your system was not found");
		}
		
		
	}

}
