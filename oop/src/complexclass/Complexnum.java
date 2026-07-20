package complexclass;

public class Complexnum {
	
	private int real;
	private int imaginary;
	
	public Complexnum(int real,int imaginary) {
		this.real = real;
		this.imaginary = imaginary;
	}
	
	public int getImaginary() {
		return imaginary;
	}
	public int getReal() {
		return real;
	}
	public void setReal(int real) {
		this.real = real;
		
	}
	public void setImaginary(int imaginary) {
		this.imaginary = imaginary;
	}
	public void print() {
		
		System.out.println(real + "+" + imaginary + "i");
	}
	public static Complexnum add(Complexnum c1,Complexnum c2) {
		int newreal = c1.real +c2.real;
		int newimag = c1.imaginary + c2.imaginary;
		Complexnum c = new Complexnum(newreal,newimag);
		return c;
	}
	public void add(Complexnum c2) {
		this.real = this.real + c2.real;
		this.imaginary = this.imaginary +c2.imaginary;
	}
	public void multiply(Complexnum c2) {
		this.real = this.real * c2.real;
		this.imaginary = this.imaginary * c2.imaginary;
	}
	
}
