package com.statementsloops;

import java.util.Scanner;

public class CountDigits {

	public static void main(String[] args) {
		
		int num=3456;
		int count=0;
	  Scanner sc=new Scanner(System.in);
	  
	  
	  for(;num>0; num=num/10) {
		  count++;
	  }
System.out.println("reverse num:" +count);
	}

}
