package com.statementsloops;

public class SumEven {
	
   static int total=0;

	public static void main(String[] args) {
		
		for( int i=0;i<10;i=i+2) {
			total=total+i;
		}
          System.out.println("sum of even numbers="  +total);
	}

}
