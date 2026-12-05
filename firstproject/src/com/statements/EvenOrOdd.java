package com.statements;

import java.util.Scanner;

public class EvenOrOdd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter");
		int a=sc.nextInt();
		
	
	if(a % 2 ==  0) {
		System.out.println("the given num is even");
	}
	else {
		System.out.println("the given num is odd");
	}
	sc.close();

}
}
