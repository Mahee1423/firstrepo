package com.java8;

interface Add{
	int display(int a,int b);
}

public class lambdaEEx2 {

	public static void main(String[] args) {
		Add d=(x,y)->x+y;
		System.out.println(d.display(10,20));
		
	}

}
