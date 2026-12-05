package com.intro;

import java.util.Scanner;

public class Another {
	static Scanner sc=new Scanner(System.in);
	static int maths,telugu,social,science,english;
	
	static double percentage() {
		double percentage=(totalMarks*100)/500;
		 System.out.println("the percentage is:");
		
	}
	
	public static void main() {
		System.out.println("main method started");
		System.out.println("enter maths marks:");
		maths=sc.nextInt();
		
		System.out.println("enter telugu marks:");
		telugu=sc.nextInt();
		
		System.out.println("enter social marks:");
		social=sc.nextInt();
		
		System.out.println("enter  science marks:");
		science=sc.nextInt();
		
		System.out.println("enter english marks:");
		english=sc.nextInt();
		
		 int totalMarks=(maths+telugu+social+english+science);
		 System.out.println("total marks are:" + totalMarks);
		 
		 percentage();
		 
		 
		
	}

}
