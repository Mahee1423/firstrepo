package com.statementsloops;

import java.util.Scanner;

public class Table {

	public static void main(String[] args) {
	 Scanner sc=new Scanner(System.in);
	 
	 System.out.println("enter a number for table:");
	int n=sc.nextInt();
	
	System.out.println("enter a range:");
	int m=sc.nextInt();
	
	for(int i=0; i<=m; i++) {
		System.out.println(n + "X" + i+ "=" +n*i);
	}
	

	}

}
