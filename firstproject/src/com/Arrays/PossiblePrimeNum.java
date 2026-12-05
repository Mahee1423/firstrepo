package com.Arrays;

import java.util.Scanner;

public class PossiblePrimeNum {
	static void	possPrime(int n){
		int temp=n;
		int value=10;
		
		while(temp >0) {
			while(value!=10000) {
			int rem=temp%10;
			prime(rem);
			temp=temp/10;
			if(temp==0) {
				temp=n;
				value=value*10;
			}
		}
		}
			
		}
	    static void prime(int rem) {
	    	int temp=rem;
	    	int count=0;
	    	for(int i=2;i<=rem;i++) {
	    		if(i%temp==0) {
	    			count++;
	    			
	    		}
	    		
	    	}
	    	if(count==1) {
	    		System.out.println("prime numbers" +temp);
	    	}
	    }
	    

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter a number");
		int n=sc.nextInt();
		
	
		
		
		
		
		

	}

}
