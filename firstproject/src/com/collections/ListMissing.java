package com.collections;

import java.util.ArrayList;
import java.util.List;

public class ListMissing {

	public static void main(String[] args) {
		List<Integer> l=new ArrayList<>();
		l.add(2);
		l.add(7);
		l.add(9);
		l.add(5);
		l.add(4);
		int n=10;
		List<Integer> missing=new ArrayList<>();
		  for(int i=1;i<=n;i++) {
			  if(!l.contains(i)) {
				  missing.add(i);
			  }
			 
		  }
		  System.out.println(missing);

	}

}
