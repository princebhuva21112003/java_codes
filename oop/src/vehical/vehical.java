package vehical;

public class vehical {
	protected String color;
	private int maxspeed;
	
//	public vehical() {
//		System.out.println("vehical constructor");
//	}
	
	public int getmaxspeed() {
		return maxspeed;
	}
	
	public void setmaxspeed(int a) {
		maxspeed = a;
	}
	
	public void print() {
		System.out.println("vehical color : " + color);
		System.out.println("vehical maxspeed : " + maxspeed);
	}
}
