package com.Arrays;

public class EqualsGivenNum {

	public static void main(String[] args) {
		int [] arr= {2,8,6,5,7,4};
		int target=14;
		for(int i=0; i<arr.length; i++) {
			for(int j=0;j<arr.length; j++) {
				if(i==j) {
					continue;
				}
				if(arr[i]+arr[j]==target) {
					System.out.println(arr[i]+ " " +arr[j]);
				}
			}
		}
	}

}
