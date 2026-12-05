package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class EvenOddCount {

	public static void main(String[] args) {
		Collection<Integer> a=new ArrayList<>();
		a.add(1);
		a.add(3);
		a.add(98);
		a.add(5);
		int evenCount=0;
		int oddCount=0;
		Iterator<Integer> itr=a.iterator();
		while(itr.hasNext()) {
			if(itr.next()%2==0) {
			 evenCount++;
		}
		else {
		oddCount++;
		}}
		
		System.out.println("oddcount" + oddCount);
		System.out.println("evencount" +evenCount);
		    
			
	}
}
