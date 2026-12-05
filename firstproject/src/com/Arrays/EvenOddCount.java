package com.Arrays;

public class EvenOddCount {

	public static void main(String[] args) {
		int even=0;
		int odd=0;
		int [] arr= {2,3,4,5,6};
		for(int i=0;i<arr.length;i++) {
			if(i%2==0) {
				even++;
			}
			else {
				odd++;
			}
		}
		System.out.println("evenCount" +even);
		System.out.println("oddCount"+odd);
	}

}
