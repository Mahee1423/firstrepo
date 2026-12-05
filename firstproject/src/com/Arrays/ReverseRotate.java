package com.Arrays;

public class ReverseRotate {
	
	

	public static void main(String[] args) {
		int[] arr= {50,40,30,20,10};
		
		reverse(arr);
		
		for(int a:arr) {
			System.out.println(a+" ");
		}}
		
       static void reverse(int[] arr) {
    	   int temp=0;
   		int start=0;
   		int end=arr.length-1;
   		
   		while(start<end) {
   			temp=arr[start];
   			arr[start]=arr[end];
   			arr[end]=temp;
   			start++;
   			end--;
   		
   		}
       }
	}


