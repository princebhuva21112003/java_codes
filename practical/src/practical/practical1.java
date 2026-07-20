package practical;

import java.util.Scanner;

public class practical1 {
	
	public static void insert(int arr[],int pos,int ele,int size) {
		int a = arr.length;
		for(int i = size;i>pos;i--) {
			arr[i] = arr[i-1];
		}
		
		arr[pos] = ele;
		size++;
		for(int i=0;i<size;i++) {
			System.out.print(arr[i]);
		}
	}
	
	public static void delete(int arr[],int pos,int size) {
		
		for(int i = pos;i<arr.length-1;i++) {
			arr[i] = arr[i+1];
		}
		size--;
		for(int i=0;i<size;i++) {
			System.out.print(arr[i]);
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
		System.out.print("if you want insert enter 1 and 2 for delete");
		int c = sc.nextInt();
		if(c==1) {
			System.out.print("enter position of insert element");
			int pos = sc.nextInt();
			System.out.print("enter element");
			int ele = sc.nextInt();
		insert(arr,pos,ele,size);
		}else {
			System.out.print("enter position of delete element");
			int pos = sc.nextInt();
		delete(arr,pos,size);
		}
		
		
	}

}
