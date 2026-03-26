package com.intro;

public class CountObjects {
	static int count=0;
	static void increment() {
		count++;
	}
	void displayCount() {
		System.out.println(count);
	}

	public static void main(String[] args) {
		CountObjects obj1=new CountObjects();
		increment();
		CountObjects obj2=new CountObjects();
		increment();
		CountObjects obj3=new CountObjects();
		increment();
		obj1.displayCount();
				
		
		
	}

}
