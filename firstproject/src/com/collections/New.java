package com.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

//An e commerce  platform is running a special promotion 


//input prices=[8,4,6,2,3]
//output=[4,2,4,2,3]

public class New {
	public static void main(String[] args) {
	 Scanner sc=new Scanner(System.in);	
	 System.out.println("enter size");
	 int n=sc.nextInt();
	 
	 int[] prices=new int[n];
	 int[] output=new int[n];
	 
	 System.out.println("enter elements");
     
	 for(int i=0;i<n;i++ ) {
		 prices[i]=sc.nextInt();
	 }
	 
	 for(int i=0;i<n;i++) {
		 int discount=0;
		 for(int j=i+1;j<n;j++) {
			 if(prices[j]<=prices[i]) {
				 discount=prices[j];				
				 break;
			 }
		 }
		 output[i]=prices[i]-discount;
	 }
	  System.out.println("output array"+ Arrays.toString(output));
	 }
  }
