package practical;

import java.util.Scanner;

public class practical2 {

	
	public static void sortedarray(int arr[],int size) {
		int temp[] = new int[arr.length];
		for(int i=0;i<size;i++) {
				if(arr[i]!=arr[i+1]) {
					temp[i]=arr[i]  ;
					
				}
						
		}
		
		
		for(int i=0;i<size;i++) {
			System.out.print(temp[i]);
			}
	}
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("enter size of arry");
		int size = sc.nextInt();
		int arr[] = new int[100];
		System.out.print("enter element");
		for(int i=0;i<size;i++) {
			arr[i] = sc.nextInt();
		}
		sortedarray(arr,size);
		
	}

}
