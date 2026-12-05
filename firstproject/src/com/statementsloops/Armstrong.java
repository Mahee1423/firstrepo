package com.statementsloops;

import java.util.Scanner;

public class Armstrong {
	 static boolean findPalin(int n){
		 boolean status=false;
		 int rev=0;
		 int r=0;
		 int temp=0;
		 
		 
		 
		 while(n>0) {
			 r=n%10;
			 n=n/10;
			 rev=n*10+(r*r*r);
		 }
		 if(temp==n) {
			 System.out.println("the given is armstrong");
		 }
		 else {
			 System.out.println("not a armstrong");
		 }
		 
		 return status ;
		
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter a number");
		int n=sc.nextInt();
		boolean store=findPalin(n);
		sc.close();

	}

}
