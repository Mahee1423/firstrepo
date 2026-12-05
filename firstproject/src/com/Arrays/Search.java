package com.Arrays;

public class Search {

	public static void main(String[] args) {
		int [] arr= {1,2,3,4,5};
		int search=3;
		boolean found=false;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==search) {
				found=true;
			}
		}
		if(found) {
			System.out.println("elemnt found");
		}
		else {
			System.out.println("not found");
		}
	}

}
