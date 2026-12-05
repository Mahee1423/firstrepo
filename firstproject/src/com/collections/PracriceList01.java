package com.collections;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class PracriceList01 {

	public static void main(String[] args) {
		List<String> l=new ArrayList<>();
		l.add(0,"html");
		l.add(1,"css");
		l.add(2,"js");
		l.add(3, "java");
		System.out.println(l);
		
		System.out.println(l.get(0));
		
		l.set(1, "react");
	System.out.println(l);
	
	l.remove(2);
	System.out.println(l);
	System.out.println(l.indexOf("maven"));
	
	ListIterator<String> itr=l.listIterator();
	while(itr.hasNext()) {
		
			System.out.println(itr.next());
		
	}
System.out.println(	l.subList(0,2));
		
		
	}

}
