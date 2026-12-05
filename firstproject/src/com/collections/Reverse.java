package com.collections;

import java.util.ArrayList;
import java.util.List;

public class Reverse {

	public static void main(String[] args) {
		List<Integer> c=new ArrayList<>();
		c.add(10);
		c.add(20);
		c.add(13);
		int left=0;
		int right=c.size()-1;
		while(left<right) {
			int temp=c.get(left);
			c.set(left, c.get(right));
			c.set(right,temp);
			left++;
			right--;
			
		}
		System.out.println(c);

	}

}
