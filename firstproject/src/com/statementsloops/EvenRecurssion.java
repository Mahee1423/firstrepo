package com.statementsloops;

import java.util.Scanner;
      
        

public class EvenRecurssion{
	
	static void EvenOrOdd (int n) {
		if(n==0) {
		
			System.out.println("even");
			return;
		}
		if(n==1) {
		System.out.println("odd");
	return;
		}
		 EvenOrOdd(n-2);
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter a number");
		int n=sc.nextInt();
		EvenOrOdd(n);
		
	}

}
