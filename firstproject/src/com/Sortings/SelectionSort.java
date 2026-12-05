package com.Sortings;

public class SelectionSort {

	public static void main(String[] args) {
		int []arr= {4,3,2,1,9,8,99,76,65};
		int temp=0;
		
		for(int i=0; i<arr.length-1;i++) {
			int minIndex=i; //i=0-->4
			
			for(int j=i+1;j<arr.length;j++) {
				if(arr[j]<arr[minIndex]) {
					minIndex=j;
					temp=arr[i];
					arr[i]=arr[minIndex];
					arr[minIndex]=temp;
				}
				
			}
			
		}
		for(int a:arr) {
			System.out.println(a +" ");
		}

	}

}
