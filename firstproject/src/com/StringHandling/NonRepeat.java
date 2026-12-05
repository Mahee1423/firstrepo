package com.StringHandling;

public class NonRepeat {

	public static void main(String[] args) {
		String str="maheem";
		
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			
			if(str.indexOf(ch)==str.lastIndexOf(ch)) {
				System.out.println("first non repeated char:" +ch);
              break;
			}
		}

	}
 
}
