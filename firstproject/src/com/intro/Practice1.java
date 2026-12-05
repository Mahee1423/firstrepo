package com.intro;

import java.util.Scanner;

public class Practice1 {
	 static Scanner sc=new Scanner(System.in);
	
	static double getSalInfo() {
		 System.out.println("enter salary:");
		double salary=sc.nextDouble();
		return salary;
	}
	 static double getBonus() {
		 System.out.println("enter bonus:");
		double bonus=sc.nextDouble();
		return bonus;
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		double salary=getSalInfo();
		double bonus= getBonus();
		System.out.println("total salary:"  + (salary+bonus));
		System.out.println("main method ended");
		
		
		 

	}

}
