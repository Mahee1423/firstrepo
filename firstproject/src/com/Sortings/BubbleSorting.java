package com.Sortings;

public class BubbleSorting {

	public static void main(String[] args) {
		int [] arr= {45,7,6,23,1,90};
		int temp=0;
		for(int i=0; i<arr.length-1; i++) {
			boolean swap=false;
			for(int j=0; j<arr.length-1-i;j++) {
			 swap=true;
				if(arr[j]>arr[j+1]) {
					temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
					
				}
			}
			if(!swap) {
				break;
			}
		}
		
		System.out.println("sorted array");
        for(int a:arr) {
        	System.out.println(a);
        }
	}

}
