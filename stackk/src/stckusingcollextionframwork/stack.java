package stckusingcollextionframwork;

import java.util.Stack;

public class stack {

	public static void main(String[] args) {
		Stack<Integer>  stack = new Stack<>();
		
		stack.push(1);
		stack.push(2);
		stack.push(3);
		stack.push(4);
		stack.push(5);
		System.out.print(stack.pop());
		System.out.print(stack.pop());
		System.out.print(stack.pop());
		System.out.print(stack.pop());
		System.out.print(stack.pop());
		
//		int arr[] = {1,2,3,4,5};
//		for(int i=0;i<arr.length;i++) {
//			stack.push(arr[i]);
//		}
//		while(!stack.isEmpty()) {
//			System.out.print(stack.pop());
//		}
		
	}

}
