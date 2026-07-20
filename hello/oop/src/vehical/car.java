package vehical;

public class car extends vehical{
	int numGear;
	boolean isConvertible;
	
//	public car() {
//		System.out.print("car constructor");
//	}
	
	public void printcar() {
//		it was print another two line
//		super.print();
		System.out.println("vehicle color : " + color);
		System.out.println("vehicle maxspeed : " + getmaxspeed());
		System.out.println("vehicle numGear : " + numGear);
		System.out.println("vehicle isConvertible : " + isConvertible);
	}
}
