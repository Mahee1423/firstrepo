package com.practiceArrays;

public class SecMax {

	public static void main(String[] args) {
		int [] arr= {2,3,4,5,6,50,49,48,51};
		int largest=arr[0];
		int secLargest=arr[0];
		
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>largest) {
				secLargest=largest;
				largest=arr[i];
			}
		
		
			else if(arr[i]>secLargest && arr[i]<largest) {
				secLargest=arr[i];
			}
		}
		System.out.println("largest"+largest);
		System.out.println("smallest"+secLargest);

	}

}
