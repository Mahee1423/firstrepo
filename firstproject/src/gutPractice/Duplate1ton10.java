package gutPractice;

import java.util.Arrays;

public class Duplate1ton10 {

	public static void main(String[] args) {
		int [] arr= {1,3,4,2,2};
		int n=arr.length;
		
		for(int i=0;i<n;i++) {
			if(arr[i]==arr[i+1]) {
				break;
				
			}
			System.out.println(Arrays.toString(arr));
		}

	}

}
