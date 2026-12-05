package com.StringHandling;

public class ReverseString {

	public static void main(String[] args) {
		String str="I LOVE VCUBE";
		String[] words=str.split(" ");
		
		for(int i=0;i<words.length;i++) {
			String word=words[i];
			
			for(int j=word.length( )-1;j>=0;j--) {
				System.out.print(word.charAt(j));
				
			}
			System.out.print(" ");
		}
	}

}
