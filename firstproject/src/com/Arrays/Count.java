package com.Arrays;

public class Count {

	public static void main(String[] args) {
		int [] arr= {2,23,12,45,222}; 
		int count=0;
       
		 for(int num:arr) {
			 while(num>0) {
				 if(num%10==2) {
					 count++;
				 }
				 num=num/10;
				 
			 }
		 }
		 System.out.println(count); 
		 
}
}