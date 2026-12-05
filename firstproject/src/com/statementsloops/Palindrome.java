package com.statementsloops;

import java.util.Scanner;

public class Palindrome {
	 static boolean findPalin(int n){
		 boolean status=false;
		 int rev=0;
		 int r=0;
		 int temp=n;
		 
		 
		 
		 while(n>0) {
			 r=n%10;//123%10 --> 3,   12%10 --->2   1%10=1
			 n=n/10;//123/10 --> 12   12/10-->1      1/10=0
			 rev=rev*10+r;//0*10+3=3   3*10+2=32     32*10+1=321
		 }
		 if(temp==rev) {
			 System.out.println("the given is palindrome");
			
		 }
		 else {
			 System.out.println("not a palindrome");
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
