package com.Arrays;

public class SecMax2 {

	public static void main(String[] args) {
		int [] arr= {10,20,5,7,15};
		int max=Integer.MIN_VALUE;
		int secmax=Integer.MIN_VALUE;
		
		for(int i=0; i<arr.length;i++) {
			if(arr[i]>max) {
				secmax=max;
				max=arr[i];
			}
			if(arr[i]<max && arr[i]>secmax) {
				secmax=arr[i];
			}}
			System.out.println(secmax);
		
		
		
	}

}
