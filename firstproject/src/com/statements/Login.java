package com.statements;

import java.util.Scanner;

public class Login {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("eneter user name:");
		String username=sc.next();
		
		System.out.println("enter password");
	    String password=sc.next();
		
		
		if(username.equals("admin") && password.equals("1234")) {
			System.out.println("login success");
		}
		else {
			System.out.println("invalid");
		}
		sc.close();
	}

}
