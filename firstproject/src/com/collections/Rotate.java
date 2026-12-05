package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Rotate {

	public static void main(String[] args) {
		List<Integer>l=new ArrayList<>();
		int key=3;
		l.add(1);
		l.add(2);
		l.add(3);
		l.add(4);
		l.add(5);
		Collections.rotate(l,key);
		System.out.println(l);
		
		
		


	}

}
