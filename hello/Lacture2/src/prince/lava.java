package prince;

import java.util.Scanner;

public class lava {

	public static void main(String[] args) {
		int arr[] = {2,3,5,9,14,16,18};
		Scanner s = new Scanner(System.in);
		int target = s.nextInt();
		int a;
		int b;
		int start = 0 ;
		int end = arr.length-1;
		while(start <= end) {
			int mid = (start + end)/2;
			if(arr[mid]>target) {
				end = mid-1;
			}
			else if(arr[mid]<target) {
				start = mid+1;
			}
			else if(arr[mid] == target){
					System.out.print(target);
					return;
					
			}
		}
		System.out.println(arr[start]);
		System.out.print(arr[end]);
		
	}

}
