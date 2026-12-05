package com.constructor;

public class Student {
	 
         int id;
         String name;
         
         Student(){
        	 id=1;
        	 name="mahee";
         }
         
        void display(){
        	 System.out.println(id);
        	 System.out.println(name);
         }
	public static void main(String[] args) {
		Student s=new Student();
	   s.display();

	}

}
