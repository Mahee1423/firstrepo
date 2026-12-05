package com.Exception;

import java.util.Scanner;

public class MaheeException {

	public static void main(String[] args) throws CustomException {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your age");
		int age=sc.nextInt();
      		
       if(age>18) {
    	   System.out.println("youre eligible for voting");
       }else {
    	   throw new CustomException("not eligible for voting");
    	   
       }
	}

}
