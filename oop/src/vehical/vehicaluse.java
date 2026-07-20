package vehical;

public class vehicaluse {

	public static void main(String[] args) {
		vehical v=new vehical();
		v.setmaxspeed(10);
		v.print();
		
		car c = new car();
		c.numGear = 10;
		c.color = "black";
		c.print();
		c.setmaxspeed(140);
		c.printcar();

	}

}
