package com.intro;

import java.util.Scanner;

public class Result {
	 static Scanner sc=new Scanner(System.in);
	
	static int maths() {
		System.out.println("enter maths marks:");
	int	maths=sc.nextInt();
	return maths;
		
	}
	
	static int science() {
		System.out.println("enter science marks:");
	int	science=sc.nextInt();
	return science;
	}
	
	static int english() {
		System.out.println("enter english marks:");
	int	english=sc.nextInt();
	return english;
	}
	
	static int social() {
		System.out.println("enter social marks:");
	int	social=sc.nextInt();
	return social;
	}
	
	static int telugu() {
		System.out.println("enter telugu marks:");
	int	telugu=sc.nextInt();
	return telugu;
	}
	 
	 
	 
	 
	 
	public static void main(String[] args) {
		System.out.println("main method started");
		
		int maths=maths();
		int science=science();
		int social=social();
		int english=english();
		int telugu=telugu();
		
		int totalMarks=(maths+science+english+telugu+social);
		System.out.println("totalMarks=" + totalMarks);
		
		double percentage=(totalMarks*100)/500;
		
		System.out.println("percentage is=" +percentage);
		sc.close();
		System.out.println("main method ended");
	
	
		
	}

}
