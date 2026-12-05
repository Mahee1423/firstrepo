package com.constructor;

public class Bank {
	int accno;
	String name;
	double balance;
	
	
	Bank(int accno,String name,double balance){
		this.accno=accno;
		this.name=name;
		this.balance=balance;
	}
    void deposit(double amount){
    	balance=balance+amount;
    	System.out.println("balance:"+ balance);
    	 
     }
      void withdraw(double amount){
    	balance=balance-amount;
    	System.out.println("balance:"+ balance);
     }
	public static void main(String[] args) {
	Bank b=new Bank( 6789,"mahee", 89.00);
	b.deposit(1000);
	b.withdraw(1000);
	}

}
