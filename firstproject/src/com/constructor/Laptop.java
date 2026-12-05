package com.constructor;

public class Laptop {
	
	String brand;
	Float ram;
	double price;
	Laptop(){
		System.out.println(brand+"" +ram+ " "+price+" ");
	}
	
	Laptop(String brand,Float ram,double price){
		this();
		 this.brand=brand;
         this.ram=ram;
		this.price=price;
		System.out.println(brand+"" +ram+ " "+price+" ");
	}

	public static void main(String[] args) {
     Laptop l=new Laptop("dell",2.3f,3000);
     Laptop l1=new Laptop();
	}

}
