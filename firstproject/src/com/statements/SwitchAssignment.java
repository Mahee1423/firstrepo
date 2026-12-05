package com.statements;

import java.util.Scanner;

public class SwitchAssignment {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int total=0;
		String yn="";
		do {
		System.out.println("enter the item uh wanted");
		System.out.println("1.pizza");
		System.out.println("2.burger");
		System.out.println("3.Drinks");
		System.out.println("press number to get items");
		int item=sc.nextInt(); 
		
	
			switch(item) {
			case 1->
			{
				System.out.println("1.pizza");
			    System.out.println("1. Veg or 2.non-veg");
			    int select=sc.nextInt();
			    switch(select) {
			    case  1->{
			    	System.out.println("onoin piza -199");
			    	total=total+199;
			    	System.out.println("cheese piza -299");
			    	total=total+299;
			    	System.out.println("corn piza -249");
			    	total=total+299;
			    	
			    
			    	
			    }
			    
			    case  2->{
			    	System.out.println("chicken tikka piza -259");
			    	total=total+259;
			    	System.out.println("chicken -359");
			    	total=total+359;
			    	System.out.println("chicken momo piza -449");	
			    	total=total+499;
			    	
			    }
			    default ->System.out.println("item not found");
			    }
			}
		
			case 2->
			{
				System.out.println("1.Burger");
			    System.out.println("1. Veg or 2.non-veg");
			    int select=sc.nextInt();
			    switch(select) {
			    case  1->{
			    	System.out.println("Burger -149");
			    	total=total+149;
			    	System.out.println("salad Burger -299");
			    	total=total+299;
			    	System.out.println("ginger Burger -199");
			    	total=total+199;
			    	
			    }
			    
			    case  2->{
			    	System.out.println("chicken Burger -150");
			    	total=total+150;
			    	System.out.println("korean burger -350");
			    	total=total+350;
			    	System.out.println("tikka burger -200");
			    	total=total+200;
			    	
			    }
			    default ->System.out.println("item not found");
			    }
			    
					}
					case 3->
			{
				System.out.println("3.Drinks");
			    System.out.println("1. soft drinks or 2.juices");
			    int select=sc.nextInt();
			    switch(select) {
			    case  1->{
			    	System.out.println("mojito -250");
			    	total=total+250;
			    	System.out.println("Mock tails -350");
			    	total=total+350;
			    
			    }
			    
			    case  2->{
			    	System.out.println("banana juice -100");
			    	total=total+100;
			    	System.out.println("strawberry juice-100");
			    	total=total+100;
			    	System.out.println("watermelon juice -100");
			    	total=total+100;
			    	
			    }
			    default ->System.out.println("item not found");
			    }
			    System.out.println("do you want more items? (y/n)");
			    yn=sc.next();
			}
			
			}
				
			
		} while(yn.equalsIgnoreCase("y"));
			System.out.println("total bill=" +total);
			
		}

		}
	


