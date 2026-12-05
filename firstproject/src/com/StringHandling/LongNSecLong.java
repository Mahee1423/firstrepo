package com.StringHandling;

import java.util.Scanner;

public class LongNSecLong {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String str=sc.nextLine();
		String arr[]=str.split( " ")	;
		
		String fisrtLong="";
		String secLong="";
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i].length()>fisrtLong.length()) {
				secLong=fisrtLong;
				fisrtLong=arr[i];
				
			}else if(arr[i].length()>secLong.length() && arr[i].length()<fisrtLong.length()) {
				secLong=arr[i];
			}
		}
		System.out.println("fistLong "+ fisrtLong);
		System.out.println("secLong "+ secLong);
	}
}
