package com.oops;



	class Adress{
		 String city;
		 
		 Adress(String city){
			 this.city=city;
		 }
		
	 }
	  
	   class Student implements Cloneable{
		   String name;
		   int id;
		   Address address;
		   
		   Student(String name,int id,Address address){
			   this.name=name;
			   this.id=id;
			   this.address=address;
			     
		   }
		   @Override
		   protected Object clone() throws CloneNotSupportedException{
			   Student ss = (Student) super.clone();
			    ss.address = new Address(ss.address.city);
			    return ss;
		   }

		   @Override
		   public String toString() {
			return "Student [name=" + name + ", id=" + id + ", Adress=" + address.city + "  ]";
		   }
	   }
	 


	public class DeepCopy {

		public static void main(String[] args) throws CloneNotSupportedException {
			
			Address adr=new Address("Hyderabad");
			Student s=new Student("mahee",1,adr);
			
			Student s1=(Student)s.clone();
			
			System.out.println("before");
			System.out.println(s);
			System.out.println(s1);
			
			System.out.println("after");
			s.address.city="vijayawada";
			
			
			
			System.out.println(s.address.city="vijayawada");
			System.out.println(s1);
			
			
		}
	
	}
	
