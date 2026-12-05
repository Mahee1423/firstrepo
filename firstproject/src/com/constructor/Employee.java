package com.constructor;

public class Employee {
	
	int id;
	String name;
	double salary;
	
	Employee(int id1,String name1,double salary1){
		id=id1;
		name=name1;
		salary=salary1;
		
		 
	 }
	 void display(){
		System.out.println(id);
		System.out.println(name);
		System.out.println(salary);
	}
	public static void main(String[] args) {
     Employee e=new Employee(1,"mahe",20000.0);
     e.display();
	

	}

}
