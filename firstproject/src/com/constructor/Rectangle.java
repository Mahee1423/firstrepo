package com.constructor;

public class Rectangle {
	   
	double length;
	double breadth;

	Rectangle(double length,double breadth){
		this.length=length;
		this.breadth=breadth;
		
	}
	
	 void display(){
		System.out.println(length);
		System.out.println(breadth);
		
	}
	
	public static void main(String[] args) {
		
		Rectangle r=new Rectangle(10,20);
		r.display();
		

	}

}
