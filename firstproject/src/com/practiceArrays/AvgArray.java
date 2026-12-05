package com.practiceArrays;

public class AvgArray {

	public static void main(String[] args) {
		int [] arr= {1,2,3,4,5};
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
		}
		System.out.println("avg array:" +sum/arr.length);

	}

}
