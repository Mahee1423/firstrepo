package com.jdbc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

public class TestCollection01 {

	public static void main(String[] args) {
		Collection<Integer> c = new ArrayList<>();
		c.add(10);
		c.add(20);
		c.add(30);
		System.out.println(c);

		Collection<Integer> c1 = new ArrayList<>();
		c1.add(10);
		c1.add(34);
		c1.add(90);

		c.addAll(c1);
		System.out.println(c);
		c.clear();
		System.out.println(c);
		System.out.println(c1.contains(9));

		Collection<Integer> numbers = new ArrayList<>();

		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);

		Collection<Integer> search = new ArrayList<>();

		search.add(10);
		search.add(20);
		
		boolean keep=numbers.retainAll(search);
		System.out.println(keep);
		System.out.println(numbers);

		System.out.println(numbers.containsAll(search));
		System.out.println(c.isEmpty());
		System.out.println(numbers.size());

		boolean result = numbers.remove(20);
		System.out.println(result);

		boolean res = numbers.removeAll(search);
		System.out.println(res);
		
		
		Collection<Integer> number = new ArrayList<>();

		number.add(10);
		number.add(15);
		number.add(20);
		number.add(25);
		number.add(30);
		number.removeIf(n ->n%2==0);
		System.out.println(number);
		
		number.stream()
		      .forEach(n->System.out.println(n));
		
		
		System.out.println(number.hashCode());
		
		Collection<Integer> numberss = new ArrayList<>();

		numberss.add(10);
		numberss.add(20);
		numberss.add(30);

		Integer[] arr = numberss.toArray(new Integer[0]);

		System.out.println(Arrays.toString(arr));

	}

}
