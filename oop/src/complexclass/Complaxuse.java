package complexclass;

public class Complaxuse {

	public static void main(String[] args) {
		Complexnum c1 = new Complexnum(2,3);
		c1.print();
		
		c1.setReal(10);
		c1.setImaginary(30);
		c1.print();
		
		Complexnum c2 = new Complexnum(2, 5);
		c1.add(c2);
		c1.print();
		c2.print();
		
		Complexnum c3 = new Complexnum(3, 2);
		c3.print();
		c3.multiply(c2);
		c3.print();
		c2.print();
		
		Complexnum c4 = Complexnum.add(c1, c3);
		c1.print();
		c3.print();
		c4.print();
		
//		Complexnum c5 = c1.conjuget();
//		c5.print();
	}

}
