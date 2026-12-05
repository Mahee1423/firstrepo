package com.intro;

public class Car {
	 String brand;
	 int price;
	 
	Car(){
		brand="audi";
		price=200000;
	}
	void display() {
		System.out.println("brand is:" +brand);
		System.out.println("price is:" +price);
	}

	public static void main(String[] args) {
		System.out.println("main method started");
          
		  Car c=new Car();
		  c.display();
		  System.out.println("main method ended");
		
	}

}
