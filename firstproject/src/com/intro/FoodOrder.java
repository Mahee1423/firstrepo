package com.intro;

import java.util.Scanner;

public class FoodOrder {
	
	static void calculate(int price,float quantity,int deliverycharges,int discount){
		float totalAmount=(price*quantity);
		float discountpercentage=(totalAmount*discount)/100;
		float finalBill=totalAmount-discountpercentage+deliverycharges;
		System.out.println(finalBill);
	
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter Price:");
		int price=sc.nextInt();
		System.out.println("enter quantity:");
		float quantity=sc.nextFloat();
		System.out.println("enter delivercharges:");
		int deliverycharges=sc.nextInt();
		System.out.println("enter discount:");
		int discount=sc.nextInt();
		
		calculate(price,quantity,deliverycharges,discount);
		
		
		
	

	}

}
