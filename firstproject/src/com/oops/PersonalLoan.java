package com.oops;

import java.util.Scanner;

public class PersonalLoan {
	
	 static Scanner sc=new Scanner(System.in);
	 
	String getCustomerAddressDetails(){
		String address=null;
		System.out.println("enetr your flat numbe:");
		String fo=sc.next();
		
		System.out.println("enetr your plot no");
		String plot=sc.next()	;
		
		System.out.println("enetr your street name");
		String street=sc.next();
		
		System.out.println("enetr your city name");
		String city=sc.next();
		
		System.out.println("enetr your PINCODE name");
		String pin=sc.next();
		
		address="Flat No:" +fo
				+",plot:"   +plot
				+" ,street:" +street
				+" ,city:" +city
				+" ,pin:"  +pin;
				 return address;
		
		 
	 }
	 
	 public boolean isValidAadhar() {
		 System.out.println("enetr your aadhar");
			String aadhar=sc.next();
		 return aadhar.matches("\\d{12}");
		 
	 }
	 public boolean isValidPhone(String phone) {
		 return phone.matches("[6-9]\\d{9}");
		 
	 }
	 public boolean isValidPAN(String pan) {
		 return pan.matches("[A-Z]{5}[0-9]{4}[A-Z]");
	 }
	 
	double getROI(){
		return 10.5; 
	 }
	 
	 
	int getCibilScore(){
		 System.out.println(" enter your cibil score:");
		 int cibil=sc.nextInt();
		 return cibil;
		 }
	 
	 
	int getCustomerAge() {
		System.out.println("customer age:");
		int age=sc.nextInt();
		return age;
	}
	
	 double getCustomerSalary(){
		System.out.println("enter your salary:");
		double salary=sc.nextDouble();
		return salary ;
				
	 }
	 
	 
	static void main(String[] args) {
		System.out.println("welcome to vchube loan banking");
		
		PersonalLoan pl=new PersonalLoan();
		
		int cibil=pl.getCibilScore();
		double salary=pl.getCustomerSalary();
		int age=pl.getCustomerAge();

		
		if(cibil > 760 && salary  > 10000000.00 && age > 25  && pl.isValidAadhar()) {
			System.out.println("congratulations your oan got approved");
		}
		else {
			System.out.println("sorry your loan got rejected");
		}
        
	}

}
