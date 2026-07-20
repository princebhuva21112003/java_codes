package class_and_object;

import java.util.Scanner;

public class Student {
	public String name;
	private int rollnumber;
	private static int numstudent;
// constructor
	
//	public Student(String n) {
//		name = n;
//	}
	
	public static int getNumstudent() {
		return numstudent;
	}
	public Student(String name,int rollnumber) {
//		System.out.println(this);
		this.name = name;
		this.rollnumber  = rollnumber;
		numstudent++;
	}
	
	
	
//	if any type of confusion than watch oop 2 video
//	public void setRollnumber(int rn) {
//	
//		if(rn <= 0 ) {
//			return;
//		}
//		rollnumber = rn;
//	}
	public int getRollNumber() {   //we not use static
		return rollnumber;
	}
	
	public void print() {
		System.out.println(name+ " : "+ rollnumber);
	}
	
	
}
