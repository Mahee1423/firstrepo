package com.Arrays;

public class StringMaxmin {

	public static void main(String[] args) {
		String [] cricket= {"rohit","kohli","mahendra singh dhoni","hardik","abhishek"};
		String max=cricket[0];
		
		for(int i=0;  i<cricket.length; i++) {
			if(cricket[i].length() > max.length()) {
				max=cricket[i];
			}
		}
		System.out.println(max);
	}

}
