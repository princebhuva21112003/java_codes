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
	public static void midpoint(Node<Integer> head) {
//		Node<Integer> newNode= new Node<Integer>(pos);
		Node<Integer> slow=head;
		Node<Integer> fast=head;
		
		 while(fast != null && fast.next != null) {
			 
			 slow = slow.next;
			 fast = fast.next.next;
		 }
		 System.out.print(slow.data);
		 
	}
	public static Node<Integer> mergesort(Node<Integer> head1,Node<Integer> head2) {
		Node<Integer> p1=head1;
		Node<Integer> p2=head2;
		Node<Integer> dummyNode= new Node<Integer>(-1);
		Node<Integer> p3 = dummyNode;
		
		while(p1 != null && p2 != null) {
			if(p1.data < p2.data) {
				p3.next = p1;
				p1 = p1.next;
			}
			else {
				p3.next = p2;
				p2 = p2.next;
			}
			p3 = p3.next;
		}
		while(p1 != null) {
			p3.next = p1;
			p1 = p1.next;
			p3 = p3.next;
		}
		while(p2 != null) {
			p3.next = p2;
			p2 = p2.next;
			p3 = p3.next;
		}
		return dummyNode.next;
		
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
		Node<Integer>head1 =  tackInput();
		Node<Integer>head2 =  tackInput();
		print(mergesort(head1,head2));
//		print(head);
		
//		head = insert(head,80,3);
//		delete(head,4);
//		print(head);
		
		
	}

}
