package com.statementsloops;

import java.util.Scanner;

public class PrimeOrNot {
	
	static boolean isprime(int n) {
		boolean flag=true;
		
		if(n==0 || n==1 ) {
			return false;
		}
		for(int i=2; i<n;i++) {
			if(n%i==0) {
				flag=false;
				break;
			}
		}
		
		return flag;
	}

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		 System.out.println("enter a number");
		 int n=sc.nextInt();
		 
		 boolean status=isprime(n);
		 
		 if(status) {
			 System.out.println("the given number is prime number:" +n);
		 }
		 else {
			 System.out.println("the given number is not prime number:");
		 }
				
	}
}
