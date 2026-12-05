package com.statementsloops;

import java.util.Scanner;

public class Count {

	public static void main(String[] args) {
		int evencount=0;
		int oddcount=0;
		
	Scanner sc=new Scanner(System.in);
	 System.out.println("enter a number");
	 int n=sc.nextInt();
	 
	 for( int i=1; i<=n; i++ ) {
		 if(i % 2==0) {
			 evencount++;
		 }
		 else {
			 oddcount++;
		 }
	 }
			System.out.println("even count:"  +evencount);
			System.out.println("odd count:" +oddcount);
	}

}
