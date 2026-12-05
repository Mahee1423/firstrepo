package com.Arrays;

public class SearchElement {

	public static void main(String[] args) {
		int [] arr= {2,3,4,5,6};
		int key=0;
		boolean found=false;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==key) {
				found=true;
				break;
			}
		}
			if(found) {
				System.out.println("element is found");
			}else {
				System.out.println("not found");
			}
		}

	

}
