package com.statementsloops;

import java.util.Scanner;

public class CaseStudy {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int attempted=0;
		int marks=0;
		
		System.out.println("enter respones for questions");
		System.out.println("1 for correct ans, 0 for incorrect ans,-1 question not attempted ");
          
		for(int i=1;i<=20;i++) {
			System.out.println("question" +i+ " ");
			
			int response=sc.nextInt();
			
			if( response==1) {
				attempted++;
				marks++;
			}else if(response==0) {
				attempted++;
			
		}
		  else if(response==-1) {
				continue;
		  }
				else {
					System.out.println("invalid input! enter only 1,0,-1");
				i--;
				}
			}
			
			double percentage=(marks/20.0)*100;
			System.out.println("result");
			System.out.println("total attempted questions: " + attempted);
			System.out.println("total marks questions: " + marks);
			System.out.println("total percentage : " +percentage+ "%");
		
		
		sc.close();
	}

}
