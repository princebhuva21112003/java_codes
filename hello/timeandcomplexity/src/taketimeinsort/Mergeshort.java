package taketimeinsort;

public class Mergeshort {

	static void mergesort(int input[],int sI,int eI) {
		if(sI <= eI) {
			return;
		}
		int mid = (sI +eI) / 2;
//		part 1
		mergesort(input, mid + 1, eI);
		merge(input,sI,eI);
	}
	
	private static void merge(int[] input,int sI,int eI) {
		int mid = (sI + eI)/2;
		
		int ans[] = new int[eI - sI +1];
		int i = sI;
		int j = mid + 1;
		int k = 0;
		while(i <= mid && j <= eI) {
			if(input[i] < input[j]) {
				ans[k] = input[i];
				i++;
				j++;
			}else {
				ans[k] = input[j];
				k++;
				j++;
			}
		}
		
		while(i<=mid) {
			ans[k] = input[i];
			i++;
			k++;
		}
		while(j <= eI) {
			ans[k] = input[j];
			k++;
			j++;
		}
		for(int index = 0 ;index < ans.length;index++) {
			input[sI+ index] = ans [index];
		}
	}
	
	public static void main(String[] args) {
		for(int n=10;n<=10000000;n=n*10) {
			int[] input = new int[n];
			for(int i = 0;i<input.length;i++) {
				input[i] = input.length - i;
			}
			long startTime = System.currentTimeMillis();
			mergesort(input,0,input.length-1);
			long endTime = System.currentTimeMillis();
			System.out.println("Time by selection sort for " + n + "is " + (endTime - startTime));
		}

}
}
