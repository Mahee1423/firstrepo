package com.statementsloops;

import java.util.Scanner;

public class StrongNum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter a number");
		int n=sc.nextInt();
		
		int temp=n;
		int sum=0;
		
		while(n>0) {
			
			int rem=n%10;
			int fact=1;
			for(int i=1; i<=rem; i++) {
				fact=fact*i;
			}
			sum=sum+fact;
			n=n/10;
		}
		System.out.println("sum" +sum);
      
		if(temp==sum) {
			System.out.println("strong num");
		}
		else {
			System.out.println("not strong num");
		}
	}

}
