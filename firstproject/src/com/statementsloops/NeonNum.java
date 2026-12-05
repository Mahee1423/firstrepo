package com.statementsloops;

import java.util.Scanner;

public class NeonNum {
	
	 static int sum=0;
	 
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		System.out.println("enter a number");
		int n=sc.nextInt();
		
		int square=n*n;
		System.out.println(" " +square);
		
		 
		
		
		while(square>0) {

		int rem=square%10;
		sum=sum+rem;
		square=square/10;}
	    
	    if(n==sum) {
	    	System.out.println("neon number");
	    }
	    else {
	    	System.out.println("not a neon number");
	    }
	
		
	}
}
