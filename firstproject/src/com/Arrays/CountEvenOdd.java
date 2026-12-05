package com.Arrays;

public class CountEvenOdd {

	public static void main(String[] args) {
		int evenCount=0;
		int oddCount=0;
		int [] arr= {1,2,3,4,5,6,7,8,9};
		for(int a:arr) {
			if(a%2==0) {
				evenCount++;
			}
			else {
				oddCount++;
			}
		}
		
		System.out.println("evencount:" +evenCount);
		System.out.println("oddcount:" +oddCount);


	}

}
