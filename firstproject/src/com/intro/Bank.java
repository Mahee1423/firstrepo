package com.intro;

public class Bank {
	//static
	static String Branch="Madhapur";
	static String BranchName="HDFC";
	//INSTANCE
	int account_number;
	String account_holder;
	int balance;

	public static void main(String[] args) {
		Bank b1=new Bank();
		Bank b2=new Bank();
		Bank b3=new Bank();
		
		
		System.out.println("main method started");
		System.out.println(b1.account_number=1234);
		System.out.println(b1.account_holder="mahee");
		System.out.println(b1.balance=9999);
		System.out.println(Branch);
		System.out.println(BranchName);
	
		

		System.out.println(b2.account_number=9876);
		System.out.println(b2.account_holder="sai");
		System.out.println(b2.balance=99876);
		System.out.println(Branch);
		System.out.println(BranchName);
		
		
		System.out.println(b3.account_number=7889);
		System.out.println(b3.account_holder="swathi");
		System.out.println(b3.balance=99876);
		System.out.println(Branch);
		System.out.println(BranchName);
		System.out.println("main method ended");
		
		
		
		

		
		

	}

}
