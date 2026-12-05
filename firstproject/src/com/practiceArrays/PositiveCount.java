package com.practiceArrays;

public class PositiveCount {

	public static void main(String[] args) {
		int[] arr= {-5,8,9,-5,4,-2};
		int count=0;
		for(int i=0;i<arr.length;i++) {
	        if(arr[i]>0) {
	        	count++;
	        }
		}
		System.out.println(count);
	}

}
