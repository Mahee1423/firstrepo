package com.interfaces;

public interface Vcube {
	
	public static final String Organization_name="Vcube";

	 public abstract void attendence();
	 
	 public abstract void mock();
	 
	 public abstract void assignments();
	 
	 public abstract void listening();
	 
	 public void write();
	 
	 //default methods introduced from java to avoid "backward compatability "prblms ,
	 // yes we can override default methods in classes,with out default keyword 
	 //by using default methods we can achieve default behavior for the classes
	 public default void casestudy() {
		 System.out.println(" by default vcube teachces everything");
		 welcome();
	 }
	 
	 public default void online () {
		 System.out.println("ppl can attend online");
	 }
	 // static methods introduced from java 8 to avoid backward comptability 
	 //but we cant override static methods in classses
	 //static methods are introduced to provide utility behv or constant behv
	 //which we cantnot override or chnage the functionalities
	 
	  static void tests() {
		  System.out.println("weekly tests");
		  
	  }
	  
	  public static void hello() {
		  System.out.println("good afternoon");
	  }
	  
	  public static void main(String []args) {
		  System.out.println("main method started");
		  hello();
	  }
	  //private methods are helping in interfaces to avoid duplicate code 
	  //from default methods
	  private void welcome() {
		  System.out.println("welcome to vcube");
		  System.out.println("welcome to vcube");
		  System.out.println("welcome to vcube");
		  System.out.println("welcome to vcube");
		  System.out.println("welcome to vcube");
		  
	  }
}