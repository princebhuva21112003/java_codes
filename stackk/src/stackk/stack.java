package stackk;

public class stack {
		private int data[];
		private int top;  // is the index of topmost element of stack
		
		public stack(){
			data = new int[10];
			top = -1;
		}
		public stack(int capacity){
			data = new int[capacity];
			top = -1;
		}
		public boolean isEmpty() {
			return(top == -1);
			// we can also write this
//			if(top == -1) {
//				return true;
//			}else {
//				return false;
//			}
		}
		public int size() {
			return top+1;
		}
		public int top() throws staticEmetyExeption {
			if(size() == 0) {
				//Stack empty exeption 
				staticEmetyExeption e = new staticEmetyExeption();
				throw e; 
			}
			return data[top];
		}
		public void push(int elme) throws StackfullExeption {
			if(size() == data.length) {
				//stack full
				StackfullExeption e = new StackfullExeption();
				throw e;
			}
			
			top++;
			data[top] = elme;
		}
		public int pop() throws staticEmetyExeption{
			if(size() == 0) {
				//Stack empty exeption 
				staticEmetyExeption e = new staticEmetyExeption();
				throw e; 
			}
			
			int temp = data[top];
			top--;
			return temp;
		}
}
