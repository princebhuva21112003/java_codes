package Linkedlist1;

import java.util.Scanner;

public class reversell {
	public static Node<Integer> reverseR(Node<Integer> head){
		if(head == null || head.next == null) {
			return head;
		}
		Node<Integer> finalhead = reverseR(head.next);
		Node<Integer> temp = finalhead;
		while(temp.next!=null) {
			temp = temp.next;
		}
		temp.next = head;
		head.next = null;
		return finalhead;
	}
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
		Node<Integer> head = tackInput();
		Node<Integer> lala = reverseR(head);
		print(lala);
	}

}
