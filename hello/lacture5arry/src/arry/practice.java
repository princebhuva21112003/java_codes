package arry;

public class practice {

	public static void main(String[] args) {
		int[][] accounts = {
	            {1,2,3},
	            {5,2,1}
	        };

	        int max = 0;

	        for(int persion = 0; persion < accounts.length; persion++) {
	            int ans = 0;
	            for(int account = 0; account < accounts[persion].length; account++) {
	                ans = ans + accounts[persion][account];
	            }

	            if(ans > max) {
	                max = ans;
	            }
	        }

	        System.out.print(max);

	}

}
