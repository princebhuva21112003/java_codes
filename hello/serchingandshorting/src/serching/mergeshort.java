package serching;

public class mergeshort {
	//nlogn
	public static void conquer(int arr[],int si,int mid,int ei) {
		int merge[] = new int[ei - si +1];
		int idx1 = si;
		int idx2 = mid+1;
		int x= 0;
		
	//O(n)
		while(idx1<=mid && idx2<=ei) {
			if(arr[idx1] <= arr[idx2]) {
				merge[x++] = arr[idx1++];
			}
			else {
				merge[x++] = arr[idx2++];
			}
		}
		while(idx1 <= mid) {
			merge[x++] = arr[idx1++];
		}
		while(idx2 <= ei) {
			merge[x++] = arr[idx2++];
		}
		for(int i = 0,j=si;i<merge.length;i++,j++) {
			arr[j] = merge[i];
		}
	}
	public static void devide(int arr[],int si,int ei) {
		if(si >=ei) {
			return;
		}
		int mid = si + (ei-si)/2;
		devide(arr,si,mid);
		devide(arr,mid+1,ei);
		conquer(arr,si,mid,ei);
		
	}
	public static void main(String[] args) {
		int arr[] = {4,2,5,3,1,6};
		int n = arr.length;
		devide(arr,0,n-1);
		//print
		for(int i=0;i<n;i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
		
	}

}
