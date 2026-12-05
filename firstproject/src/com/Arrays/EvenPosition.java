package com.Arrays;

public class EvenPosition {

	public static void main(String[] args) {
		int [] arr= {1,2,3,4,5};
		
		System.out.println("even position elements");
		for(int i=0;i<arr.length;i++) {
			if(i%2==0) {
				System.out.println(arr[i]);
				
			}
		}

	}

}
