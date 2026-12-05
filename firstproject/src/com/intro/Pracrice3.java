package com.intro;

import java.util.Scanner;

public class Pracrice3 {
	 static double getArTri(double base,double height){
		 double arTri=0.5* base * height;
		 return arTri;
		
	}
	 static double getArRect(double length,double breadth) {
		 double arRect= length * breadth;
		 return arRect;
	 }
	 
	 static double getArSq(double side) {
		 double arSq=side * side;
		 return arSq;
	 }
	 static double getArCir(double r) {
		 double arCir=Math.PI * r *r;
		 return arCir;
	 }

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		  
		System.out.println("enter base:");
		double base=sc.nextDouble();
		
		System.out.println("enter height");
		double height=sc.nextDouble();
	double AreaOfTriangle=	getArTri(base,height);
	System.out.println("area of triangle is :" + AreaOfTriangle );
	
	
	System.out.println("enter length:");
	double length=sc.nextDouble();
	
	System.out.println("enter breadth:");
	double breadth=sc.nextDouble();
	double AreaOfRectangle=getArRect(length,breadth);
	System.out.println("aea of reactangle:" + AreaOfRectangle );
	
	
	System.out.println("enter side:");
	double side=sc.nextDouble();
	 double AreaOfSquare=getArSq(side);
	 System.out.println("area of square:" + AreaOfSquare);
	 
	 System.out.println("enter radius:");
	 double radius=sc.nextDouble();
	 double AreaOfCircle =getArCir(radius);
	 System.out.println("area of circle" + AreaOfCircle);
	 System.out.println("main method ended");
	 sc.close();
	}

}
