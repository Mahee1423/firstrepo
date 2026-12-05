package com.constructor;

public class Overloading {
	
	int id;
	String name;
	double salary;
	
	
	Overloading(){
		System.out.println("default constructor");
	}
	Overloading(int id){
		System.out.println(id);
	}
	Overloading(int id,String name){
		System.out.println(id+ " " +name);
	}
	 Overloading(int id,String name,double salary){
		 System.out.println(id+ " "+ name+" "+salary);
	 }

	public static void main(String[] args) {
		Overloading o1=new Overloading();
		Overloading o2=new Overloading(1);
		Overloading o3=new Overloading(1,"mahee");
		Overloading o4=new Overloading(1,"narsi",3000);
	}

}
