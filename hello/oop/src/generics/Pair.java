package generics;

public class Pair<T> {

	private T first;
	private T second;
	
	public Pair(T first,T second) {
		this.first = first;
		this.second = second;
	}

	public T getFirst() {
		return first;
	}
	public void setfirst(T first) {
		this.first = first;
	}
	
	
	public T getSecond() {
		return second;
	}
	
	public void setsecond(T second) {
		this.second = second;
	}
	
}
