package queue;

public class QueueUsingArray {
	private int data[];
	private int front;  //index at which front element store
	private int rear;	//index at which end element store
	private int size;
	
	public QueueUsingArray() {
		data = new int[10];
		front = -1;
		rear = -1;
		size = 0;
	}
	
	public QueueUsingArray(int capacity) {
		data = new int[capacity];
		front = -1;
		rear = -1;
		size = 0;
	}
	
	int size() {
		return size;
	}
	
	boolean isEmpty() {
		return rear == -1;
	}
	int front() throws QueuEmptyException {
		if(size == 0) {
			throw new QueuEmptyException();
		}
		return data[front];
	}
	void enqueue(int element) throws queueoerfullexeption {
		
		if(size == 0) {
			throw new queueoerfullexeption();
		}
		
		if(size == 0) {
			front = 0;
		}
		size++;
		rear = (rear + 1)%data.length;
//		rear++;
//		if(rear == data.length) {
//			rear = 0;
//		}
		data[rear] = element;
	}
	
	int dequeue() throws QueuEmptyException{
		if(size == 0) {
			throw new QueuEmptyException();
		}
		int temp = data[front];
		front = (front+1)%data.length;
//		front++;
//		if(front == data.length) {
//			front = 0;
//		}
		size--;
		if(size == 0) {
			front = -1;
			rear = -1;
		}
		return temp;
		
	}
	
}
