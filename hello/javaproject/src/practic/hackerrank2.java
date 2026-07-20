package practic;
import java.util.Stack;
public class hackerrank2 {

	public static boolean isValid(String s) {
		
		Stack<Character> st= new Stack<>();
		int n = s.length();
		boolean ans = true;
		for(int i=0;i<n;i++) {
			if(s.charAt(i) == '{' || s.charAt(i) == '[' || s.charAt(i) == '(') {
				st.push(s.charAt(i));
			}
			else if(s.charAt(i) == ')') {
				if(!st.isEmpty() && st.peek() == '(' ) {
					st.pop();
				}
				else {
					ans = false;
					break;
				}
			}
			else if(s.charAt(i) == '}') {
				if(!st.isEmpty() && st.peek() == '{' ) {
					st.pop();
				}
				else {
					ans = false;
					break;
				}
			}
			else if(s.charAt(i) == ']') {
				if(!st.isEmpty() && st.peek() == ']' ) {
					st.pop();
				}
				else {
					ans = false;
					break;
				}
			}
		}
		if(!st.isEmpty()) {
			return false;
		}
		else {
			return ans;
		}
	}
	
	public static void main(String[] args) {
		String s = "(())";
		if(isValid(s)) {
			System.out.println("valid string");
		}
		else {
			System.out.println("invalid string");
		}
	}

}
