package com.constructor;

public class Student1 {
	 int id;
	 String name;
	 
	 
	 Student1(int id,String name){
		 this.id=id;
		 this.name=name;
		 
	 }
	 Student1 s1(Student1 s){
		 this.id=s.id;
		 
	 }
	 
	 

	public static void main(String[] args) {
		Student1 s1=new Student1(1,"mahee");
		Student1 s2=new Student1(s1);
	

	}

}
