package com.oops;



class Address{
	 String city;
	 
	 Address(String city){
		 this.city=city;
	 }
	
 }
  
   class Student implements Cloneable{
	   String name;
	   int id;
	   Address Address;
	   
	   Student(String name,int id,Address address){
		   this.name=name;
		   this.id=id;
		   this.Address=address;
		     
	   }
	   @Override
	   protected Object clone() throws CloneNotSupportedException{
		   return super.clone(); 
	   }

	   @Override
	   public String toString() {
		return "Student [name=" + name + ", id=" + id + ", Address=" + Address.city + "  ]";
	   }
   }
 


public class ShallowCopy {

	public static void main(String[] args) throws CloneNotSupportedException {
		
		Address adr=new Address("Hyderabad");
		Student s=new Student("mahee",1,adr);
		
		Student s1=(Student)s.clone();
		
		System.out.println("before");
		System.out.println(s);
		System.out.println(s1);
		
		System.out.println("after");
		s.Address.city="vijayawada";
		
		System.out.println(s);
		System.out.println(s1);
		
		
	}

}
