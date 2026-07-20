package class_and_object;

import java.util.Scanner;

public class Studentuse {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		String n;
		int rn;
		Student s1 = new Student("krunal",212); //after make new constructor we sure that we write some thing
//		System.out.println(s1);
		s1.print();
//		s1.name = "Ankush";
//		s1.rollnumber=123;
//		if we change rollenumber than we use 
//		s1.setRollnumber(-123);
		
		Student s2 = new Student("Manisha",121);
//		System.out.println(s2);
		s2.print();
//		s2.name = "manisha";
//		s2.setRollnumber(224);
//		s2.rollnumber = 124;
//		System.out.print(s2);
//		System.out.println(s1.numstudent());
//		System.out.println(s2.numstudent());
//		System.out.println(Student.numstudent());
		System.out.println(s1.getNumstudent());
		System.out.println(s2.getNumstudent());
		System.out.println(Student.getNumstudent());  // we can acces all class in static
//		System.out.print(student.name);   we can not use this but in static we use all class name


	}

}
