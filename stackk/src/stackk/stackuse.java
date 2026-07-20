package stackk;

public class stackuse {

	public static void main(String[] args) throws StackfullExeption, staticEmetyExeption{
		stack stack1 = new stack();
//		for(int i=1;i<=5;i++) {
//			stack1.push(i);
//		}
//		while(stack1.isEmpty() != false) {
//			try {
//				System.out.println(stack1.pop());
//			} catch (staticEmetyExeption e) {
//				// TODO Auto-generated catch block
////				e.printStackTrace();
//			}
//		}
		stack1.push(1);
		stack1.push(2);
		stack1.push(3);
		stack1.push(4);
		stack1.push(5);
		System.out.println(stack1.pop());
		System.out.println(stack1.pop());
		System.out.println(stack1.pop());
		System.out.println(stack1.pop());
		System.out.println(stack1.pop());
	}

}
