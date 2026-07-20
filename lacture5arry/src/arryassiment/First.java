package arryassiment;
import java.util.Scanner;
public class First {

	public static void main(String[] args) {
		Scanner p= new Scanner(System.in);
		System.out.println("enter your number to you want it repeat");
		int n=p.nextInt();
		
		int j;
		int i;
		int l;
		int k;
	for(j=0;j<n;j++) {
		System.out.println("enter your number you want to input in arry");
		int t = p.nextInt();
		int input[] = new int[t];
		for(i=0;i<t;i++) {
			input[i] = p.nextInt();
		
		}
		for(i=0;i<t;i++) {
		int cnt = 0;
		for(j=0;j<n;j++) {
			if(input[j] == input[i])cnt++;
		}
		if(cnt==1) {
			System.out.println(input[i]);
		}
		}
	}
	}
	}


