package com.statementsloops;

import java.util.Scanner;

public class Fibonacci {

	public static void main(String[] args) {
		
     Scanner sc=new Scanner(System.in);
      
     System.out.println("enter a range ");
     int n=sc.nextInt();
     
    int  n1=0;
     int n2=1;
     System.out.println(n1+ "  " +n2);
     
     for( int i=5; i<=50; i++) {
    	 int n3=n1+n2;
    	 
    	 if(n3>=i && n3<=50) {
        	 break;
         }
     
    
    	 System.out.println(" " +n3);
    	 n1=n2;
         n2=n3;
     }   
     
    
	}

}
