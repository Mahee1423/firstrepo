package com.statementsloops;

import java.util.Scanner;

public class IsPerfect {
	
	static boolean isPerfect(int n){
		boolean status=false;
		int sum=0;
		
		
		for(int i=1;i<=n/2;i++) {
			if(n%i==0) {
				sum=sum+i;
			}
			if(sum==n) {
				status=true;
			}
		}
		return status;
		
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter a number");
		int n=sc.nextInt();
		
		 boolean flag=isPerfect(n);
		 
		 if(flag) {
			 System.out.println("the given number is perfect");
		 }
		 else {
			 System.out.println("not");
		 }

	}

}
