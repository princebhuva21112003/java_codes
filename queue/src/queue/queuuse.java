package queue;

public class queuuse {

	public static void main(String[] args) throws queueoerfullexeption, QueuEmptyException  {
		QueueUsingArray queue = new QueueUsingArray();
		for(int i=0;i <=5;i++) {
			try {
				queue.enqueue(i);
			} catch (queueoerfullexeption e) {
			
			}
		}
		while(!queue.isEmpty()) {
try {
	System.out.print(queue.dequeue());
} catch (QueuEmptyException e) {
	// TODO Auto-generated catch block
//	e.printStackTrace();
}
		}
//		queue.enqueue(1);
//		queue.enqueue(2);
//		queue.enqueue(3);
//		queue.enqueue(4);
//		System.out.print(queue.dequeue());
//		System.out.print(queue.dequeue());
		
	}

}
