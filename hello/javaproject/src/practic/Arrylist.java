package practic;
import java.util.ArrayList;
import java.util.Scanner;
public class Arrylist {

	public static void main(String[] args) {
		
		ArrayList<Integer> list1 = new ArrayList<>();
		Scanner pb = new Scanner(System.in);
		int a=pb.nextInt();
		while(a != -1) {
			
			list1.add(a);
			a = pb.nextInt();
		}
		for(int i=0;i<list1.size();i++) {
			System.out.print(list1.get(i));
		}
}
		
		
	

}
