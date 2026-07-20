package stacksusingll;

public class Stacksusingll {
	
	public static Node head;
	public int size;
	
	public static boolean isEmpty() {
		return head == null;
	}
	public void push(int data) {
		Node newNode = new Node(data);
		if(isEmpty()) {
		head = newNode;
		return;
		}
		newNode.next = head;
		head = newNode;
	}
	public static int pop() {
//		if(isEmpty()) {
//			return -1;
//		}
		int top = head.data;
		head = head.next;
		return top;
	}
	public static int peek() {
//		if(isEmpty()) {
//			return -1;
//		}
		return head.data;
	}
	
}
