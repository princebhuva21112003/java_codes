package Assiment;

import java.util.Scanner;

public class Nodeuse {

	public static Node<Integer> tackInput(){
		Node<Integer> head = null;
		Scanner s = new Scanner(System.in);
		int data = s.nextInt();
		
		while(data != -1) {
			Node<Integer> newNode= new Node<Integer>(data);
			if (head == null) {
				head = newNode;
			}else {
				Node<Integer> temp = head;
				while(temp.next != null) {
					temp = temp.next;
				}
				temp.next = newNode;
			}
			data = s.nextInt();
		}
		return head;
	}
	
	public static void print(Node<Integer> head) {
		
//		Node<Integer> temp = head;
		while(head != null) {
			System.out.print(head.data + " ");
			head = head.next;
		}
		System.out.println();
//		head = temp;
//		while(head != null) {
//			System.out.println(head.data + " ");
//			head = head.next;
//		}
	}
	

	
	public static void main(String[] args) {
		Scanner p = new Scanner(System.in);
		Node<Integer>head =  tackInput();
		int a = p.nextInt();
//		head = insert(head,80,3);
//		print(head);
		
		
	}

}
