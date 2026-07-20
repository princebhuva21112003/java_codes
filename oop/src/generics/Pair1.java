package generics;

public class Pair1<T , V> {
	private T first;
	private V second;
	
	public Pair1(T first,V second) {
		this.first = first;
		this.second = second;
	}

	public T getFirst() {
		return first;
	}
	public void setfirst(T first) {
		this.first = first;
	}
	
	
	public V getSecond() {
		return second;
	}
	
	public void setsecond(V second) {
		this.second = second;
	}
	
}
