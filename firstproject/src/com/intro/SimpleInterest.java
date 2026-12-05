package com.intro;

import java.util.Scanner;

public class SimpleInterest {
	
	static void calculatesi(int amount,double rateOfIntrest,int time) {
		 double simpleIntrest=(amount*rateOfIntrest*time)/100;
		 System.out.println("simple intrest is:"  + simpleIntrest);
		
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter amount");
		int amount=sc.nextInt();
		
		System.out.println("enter rate of intrest");
		double rateOfIntrest=sc.nextDouble();
		
		System.out.println("enter time");
		int time=sc.nextInt();
		
		calculatesi(amount,rateOfIntrest,time);
		
		

	}

}
