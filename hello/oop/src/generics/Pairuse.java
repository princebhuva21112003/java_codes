package generics;


public class Pairuse {

	public static void main(String[] args) {
		Pair<String> p=new Pair<String>("ab","cd");
		p.setfirst("abcdf");
		System.out.println(p.getFirst());
		
		Pair<Integer> p1=new Pair<Integer>(5,6);
		p1.setfirst(5);
		System.out.println(p1.getFirst());
	}

}
