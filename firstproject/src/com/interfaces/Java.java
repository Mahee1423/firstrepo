package com.interfaces;

public class Java implements Vcube{

	
	public void attendence() {
		System.out.println("attendence must");
	}

	@Override
	public void mock() {
		System.out.println("mock n rock");
		
	}

	@Override
	public void assignments() {
		System.out.println("write assignments");
		
	}

	@Override
	public void listening() {
		System.out.println("should listen");
		
	}

	@Override
	//default can ovverride but no with default keyword
	//if we use default keyword in classes will get ce
	//default methods are allowed only in interfaces
	public void write() {
		System.out.println("write");
		
	}
	//@Override
	//static methods we cannot override  
	//but we can same static method inside the hild classes 
	//which is not overriding will consider it as method hiding
	static void tests() {
		  System.out.println("weekly tests");
	  }
	
}
