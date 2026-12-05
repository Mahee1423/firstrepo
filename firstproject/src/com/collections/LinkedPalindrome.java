package com.collections;

import java.util.LinkedList;
import java.util.List;

public class LinkedPalindrome {

	public static void main(String[] args) {
		LinkedList<Integer> l=new LinkedList<>();
		l.add(1);
		l.add(2);
		l.add(3);
		l.add(2);
		l.add(1);
		Boolean palindrome=true;
		
		int left=0;
		int right=l.size()-1;
		
		while(left<right) {
			if(!l.get(left).equals(l.get(right))) {
				palindrome=false;
				break;
			}
			left++;
			right++;
			
		}
		if(palindrome) {
			System.out.println("the given no is palinfrome");
		}
		else {
			System.out.println("not palindrome");
		}
		
	}

}
