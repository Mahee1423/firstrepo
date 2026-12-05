package com.constructor;

public class Chaining {
	
	int id;
	String name;
	
	Chaining(){
		System.out.println("default constructor");
	}
     public Chaining(int id) {
    	 this();
		this.id = id;
		System.out.println(id);
		
	}
	 Chaining( int id,String name){
		 this(id);	
		 this.name = name;
		 System.out.println(name);
	}
 
	 
     
	public static void main(String[] args) {
		Chaining c1=new Chaining();
		Chaining c2=new Chaining(1);
		Chaining c3=new Chaining(1,"mahee");
		

	}

}
