package practical;

public class practical3 {

	public static void main(String[] args) {
		int arr[] = {2,4,5,3,7,6};
		int temp;
		for(int i = 0;i<arr.length;i++) {
			for(int j = i;j<arr.length;j++) {
				if(arr[i]>arr[j]) {
					temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		for(int i=0;i<arr.length-1;i++) {
			System.out.print(arr[i]);
		}

	}

}
