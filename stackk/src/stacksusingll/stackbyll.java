package stacksusingll;

public class stackbyll {

	public static void main(String[] args) {
		Stacksusingll s = new Stacksusingll();

		s.push(3);
		s.push(4);
		s.push(5);
		s.push(6);
		s.push(7);
		
		int i=0;
		while(!s.isEmpty()) {
			System.out.println(s.peek());
			s.pop();
			i++;
		}
	}

}
