package com.constructor;

public class calculate {
	
	int a;
	int b;
	
	calculate(){
		
		System.out.println("no values");
		
		
	}
	calculate(int a,int b){
		this.a=a;
		this.b=b;
		System.out.println(a+b);
		
		
	}
	
	public static void main(String args[]) {
		calculate c2=new calculate();
		calculate c11=new calculate(2,5);
		}

}
