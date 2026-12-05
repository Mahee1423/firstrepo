package com.statementsloops;

import java.util.Scanner;

public class SumWhileMethod {
	
	  static int sumMethod(int n){
		  int status=0;
			 int sum=0;
			 int r=0;
			 
			 while(n>0) {
				 r=n%10;
				 n=n/10;
				 sum=sum+r;
			 }
			return sum;
		
	}

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		 System.out.println("enter a number");
		 int n=sc.nextInt();
		 
		 int flag =sumMethod(n);
		 System.out.println("the given number sum is:" +flag);
	}

}
