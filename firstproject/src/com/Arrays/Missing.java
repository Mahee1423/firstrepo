package com.Arrays;

public class Missing {

	public static void main(String[] args) {
		int [] arr= {1,2,3,5};
		int sum=0;
		int n=5;
		for(int a:arr) {
			sum=sum+a;
			
		}
		int total=(n*(n+1))/2;
		int missing=total-sum;
		System.out.println("missing number:" +missing);
	}

}
