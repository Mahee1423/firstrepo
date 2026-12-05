package com.Arrays;

public class MoveEnd0s {

	public static void main(String[] args) {
		int temp=0;
		int [] arr= {2,0,5,3,9,0,1};
		for(int i=0; i<arr.length;i++) {
			
			if(arr[i]==0) {
				
				for(int j=i+1;j<arr.length;j++) {
					temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
					
					if(arr[i]!=0) {
						break;
					}
				}
				
			}	
  
		}
		for(int a:arr) {
			System.out.println(a);
		}
}
}