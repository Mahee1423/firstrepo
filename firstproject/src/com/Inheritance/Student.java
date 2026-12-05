package com.Inheritance;

class Student extends Person{
	static int rollno;
	 
	 static void displayStudent() {
		 System.out.println("rollno:" + rollno);
		 		 
	 }
	 public static void main(String[] args) {
			

		
	
	 Student s=new Student();
	 s.age=21;
	 s.name="mahee";
	 s.rollno=130;
	 s.displayStudent();
	 s.display();
	 
	 } 
	 
}
