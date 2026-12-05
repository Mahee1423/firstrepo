package com.interfaces;

public class TestVcube {

	public static void main(String[] args) {
		
		System.out.println("------java obj info--------");
		System.out.println("should listen");
		System.out.println(Vcube.Organization_name);
            
		//upcasting
		Vcube  j=new Java();
		j.mock();
		j.assignments();
		j.attendence();
		j.listening();
		j.casestudy();
		j.online();
		
		
		//actual class methods we can 
		//but not in interface static methods,we can by  using interface name
		//This static method of interface Vcube can only be accessed as Vcube.tests
		Vcube.tests();
        Vcube.hello();
		
		System.out.println("----python info------");
		Vcube  p=new Python();
		p.mock();
		p.assignments();
		p.attendence();
		p.listening();
		p.online();
		
		Vcube v=new Devops();
		v.casestudy();
	}

}
