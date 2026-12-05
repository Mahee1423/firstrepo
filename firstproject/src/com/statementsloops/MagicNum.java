package com.statementsloops;

import java.util.Scanner;

public class MagicNum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a num");
		int n=sc.nextInt();
		
		
		while(n>9) {
			int sum=0;
			
			
			while(n>0) {
				int r=n%10;
				 n=n/10;
				 sum=sum+r;
			
			}
			n=sum;
		}
			if(n==1) {
				System.out.println("magic number");
			}else {
				System.out.println("not a magic number");
			}
		}
				
		

	}


