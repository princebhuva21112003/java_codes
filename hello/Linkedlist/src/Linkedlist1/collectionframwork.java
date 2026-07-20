
package Linkedlist1;
import java.util.LinkedList;
public class collectionframwork {
		public static void main(String[] args) {
			LinkedList<Integer> list = new LinkedList<>();
			// for add in list
			list.add(10);
			list.add(20);
			//for add first in list
			list.addFirst(30);
			//for size of ll
			System.out.println(list.size());
			//print elment one by one
			for(int i=0;i < list.size();i++) {
				System.out.println(list.get(i));
			}
		}
	
}
