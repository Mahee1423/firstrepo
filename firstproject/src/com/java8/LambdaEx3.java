package com.java8;

interface Square{
	int find(int a);
}

public class LambdaEx3 {

	public static void main(String[] args) {
	
		Square s=(a)->a*a;
		System.out.println(s.find(6));
		
	}

}
