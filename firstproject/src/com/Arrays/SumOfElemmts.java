package com.Arrays;

public class SumOfElemmts {
    
	  public static void main(String[] args) {
		   int sum=0;
		   int avg=0;
		   int [] arr= {10,10,10,10};
		   
		   for(int a:arr) {
			   sum=sum+a;
			   avg=sum/arr.length;
	
		   }
		   System.out.println("sum of elements:" +sum);
		   System.out.println("average:" +avg);
 }
}