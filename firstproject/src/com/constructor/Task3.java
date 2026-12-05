package com.constructor;

public class Task3 {
	int id;
	String name;
	double salary;
	
	Task3(int id,String name,double salary){
		this.id=id;
		this.name=name;
		this.salary=salary;
		
	}
     void display() {
    	 System.out.println(id +" " +name+" " +salary+ " ");
     }
	public static void main(String[] args) {
		Task3 t=new Task3( 1,"mahee",3000);
		Task3 t1=new Task3(2,"sai",3000);
		t.display();
		t1.display();
		

	}

}
