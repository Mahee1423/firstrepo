package com.StringHandling;

public class AlternateChar {

	public static void main(String[] args) {
		String str = "Medplus requirement";

		String s1 = "";
		String s2 = "";

		for (int i = 0; i < str.length();) {
			for (int j = 0; j < 2 && i < str.length(); i++, j++) {
				s1 = s1 + str.charAt(i);
			}

			for (int j = 0; j < 2 && i < str.length(); i++, j++) {
				s2 = s2 + str.charAt(i);

			}
		}
		System.out.println(s1);
		System.out.println(s2);
	}
}
