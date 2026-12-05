package com.java8;

interface Demo{
	void display();
}

public class LambdaEx {

	public static void main(String[] args) {
		Demo d=()->
		 System.out.println("hello world");
		d.display();
	}

}
