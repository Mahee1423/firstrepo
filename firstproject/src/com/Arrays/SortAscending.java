package com.Arrays;

public class SortAscending {

	public static void main(String[] args) {
		int [] arr= {1,5,7,4};
		 int temp=0;
		 
		 for(int i=0;i<arr.length;i++) {
			 for(int j=i+1; j<arr.length;j++) {
				  if(arr[i]<arr[j]) {
					  temp=arr[j];
					  arr[j]=arr[i];
					  arr[i]=temp;
				  }
			 }
			
		 }
		for(int a:arr) {
			System.out.println(a);
	}

	}
}
