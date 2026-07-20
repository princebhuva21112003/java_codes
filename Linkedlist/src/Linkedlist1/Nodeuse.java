package Linkedlist1;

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
	
	public static Node<Integer> insert(Node<Integer> head,int data,int pos) {
		 Node<Integer> newNode= new Node<Integer>(data);
		 if(pos==0) {
			 newNode.next = head;
			 head = newNode;
			 return newNode;
		 }
		 int i = 0;
		 Node<Integer> temp = head;
		 while(i < pos - 1) {
			 temp = temp.next;
			 i++;
		 }
		 newNode.next = temp.next;
		 temp.next = newNode;
		 return head;
		 
	}
	public static void delete(Node<Integer> head,int pos) {
//		Node<Integer> newNode= new Node<Integer>(pos);
		int i = 0;
		 Node<Integer> temp = head;
		 while(i < pos - 1) {
			 temp = temp.next;
			 i++;
		 }
		 if(temp.next!= null) {
		 temp.next = temp.next.next;
		 }
	}
	public static void main(String[] args) {
//   LINKED WITH ONE ARRAY TO ANOTHER ARRY
//		Node<Integer> node1 = new Node<Integer>(10);
//		System.out.println(node1.data);
//		System.out.println(node1.next);
//		Node<Integer> node2 = new Node<Integer>(20);
//		node1.next = node2;
//		System.out.println(node2);
//		System.out.println(node1.next);
//		System.out.println(node1.next.data);
		
//		before make take input
//		Node<Integer> node1 = new Node<Integer>(10);
//		Node<Integer> node2 = new Node<Integer>(20);
//		Node<Integer> node3 = new Node<Integer>(30);
//		
//		node1.next = node2;
//		node2.next = node3;
//		
//		Node<Integer> head = node1;
//		print(head);
		Node<Integer>head =  tackInput();
//		head = insert(head,80,3);
//		delete(head,4);
//		print(head);
		
		
	}

}
