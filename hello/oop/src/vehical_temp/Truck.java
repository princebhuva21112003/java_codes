package vehical_temp;

import vehical.vehical;

public class Truck extends vehical {
		int maxloadingcapacity;
		public void print() {
			System.out.print("Truck capacity: " + maxloadingcapacity);
			System.out.print("Truck color: " + color);
			System.out.print("Truck speed: " + getmaxspeed());
		}
	
}
