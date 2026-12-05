package com.intro;

public class Bank2 {
	//INSTANCE
	 static int accountNo=101;
	String name;
	int balance;
	

	{
		accountNo=accountNo+1;
	}
	void method1(){
		System.out.println(accountNo);
		System.out.println(name);
		System.out.println(balance);
		
	}

	public static void main(String[] args) {
		Bank2 b1=new Bank2();
		b1.name="mahee";
	    b1.balance=100000;
	    b1.method1();
	    
		Bank2 b2=new Bank2();
		b2.name="sai";
		b2.balance=13982;
	    b2.method1();
		Bank2 b3=new Bank2();
		b3.name="swathi";
		b3.balance=665432;
		b3.method1();
		
		
		

	}

}
