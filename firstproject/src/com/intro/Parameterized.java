package com.intro;

public class Parameterized {
	String name ;
	int age;
	
	Parameterized(String name,int age){
		this.name=name;
		this.age=age;
		
	}
	
	public static void main(String[] args) {
	System.out.println("main method started");
	Parameterized p=new Parameterized("mahee",22 );
	System.out.println(p.name);
	System.out.println(p.age);
	}

}
