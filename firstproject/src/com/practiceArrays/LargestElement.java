package com.practiceArrays;

public class LargestElement {

	public static void main(String[] args) {
//	int [] a=new int[5];
		int[] arr= {2,3,4,5,6};
		int largest=arr[0];
		
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>largest) {
				largest=arr[i];
			}
			
		}
		System.out.println("larget is"+largest);
	

	}

}
