package com.intro;

import java.util.Scanner;

public class Practice2 {
	 static  void getAge( int age){
		 System.out.println(age);
		
	}
	 static void getName(String name) {
		 System.out.println(name);
	 }
	 static void getSalary(double salary) {
		 System.out.println(salary);
	 }
	 static void fatherNmae(String father) {
		 System.out.println("father name:");
	 }
	 static void mother(String mother) {
		 System.out.println(mother);
	 }
	 static void brother(String brother) {
		 System.out.println(brother);
	 }
	 static void pet(String pet) {
		 System.out.println(pet);
	 }
	 static void bestFriend(String best) {
		 System.out.println(best);
	 }
	 static void Friend(String friend) {
		 System.out.println(friend);
	 }
	 static void love(String love) {
		 System.out.println(love);
	 }

	public static void main(String[] args) {
		System.out.println("main method started");
     Scanner sc=new Scanner(System.in);

       System.out.println("enter age:");
       int age=sc.nextInt();
       
       System.out.println("enter name:");
       String name=sc.nextLine();
	   sc.nextLine();
	   
	   System.out.println("enter salary:");
	   double salary=sc.nextDouble();
	   
	   System.out.println("enter fathername:");
	   String father=sc.nextLine();
	   sc.nextLine();
	   
	   System.out.println("enter mothername:");
	   String mother=sc.nextLine();
	 
	   
	   System.out.println("enter brotherrname:");
	   String brother=sc.nextLine();
	   
	   System.out.println("enter petname:");
	   String pet=sc.nextLine();
	 
	   
	   System.out.println("enter bestfriendname:");
	   String best=sc.nextLine();
	
	   
	   System.out.println("enter friendname:");
	   String friend=sc.nextLine();

	   
	   System.out.println("enter lovename:");
	   String love=sc.nextLine();

	   
	   
	   
	   
	   
	   
	   
	   
	   
	  sc.close();
	  System.out.println("main method ended");
	  
	   }

}
