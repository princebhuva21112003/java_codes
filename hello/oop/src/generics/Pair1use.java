package generics;

public class Pair1use {

	public static void main(String[] args) {
		Pair1<String,String> p=new Pair1<String,String>("ab","cd");
		p.setfirst("abcdf");
		System.out.println(p.getFirst());
		
		Pair1<Integer,String> p1=new Pair1<Integer,String>(1,"abc");
		p1.setfirst(1);
		System.out.println(p1.getFirst());
		
//		if we make three int but not make another parameater in pair class than we make pair object and in pair class we make second int function
		int a=5;
		int b = 4;
		int c = 6;
		Pair1<Integer, Integer> internalpair = new Pair1<>(a,b);
		Pair1<Pair1<Integer,Integer>,Integer> p3 = new  Pair1<>(internalpair,c);
		System.out.println(p3.getSecond());
		System.out.println(p3.getFirst().getFirst());
		System.out.println(p3.getFirst().getSecond());   //watch 6.generic in last two minut
		
	}

}
