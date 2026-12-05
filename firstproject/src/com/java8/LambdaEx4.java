package com.java8;

interface Check{
	boolean Even(int n);
}

public class LambdaEx4 {

	public static void main(String[] args) {
		Check c=(n)->n%2==0;
		System.out.println(c.Even(6));
		

	}

}
