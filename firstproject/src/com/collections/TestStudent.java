package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestStudent {

	private static final List Student = null;

	public static void main(String[] args) {
		Student s1=new Student(1,"mahee",99);
		Student s2=new Student(1,"narsi",93);
		Student s3=new Student(1,"sai",49);
		
		List<Student> s=new ArrayList<Student>();
		s.add(s1);
		s.add(s2);
		s.add(s3);
		
		Comparator<Student> c=new Comparator<Student>(){

			@Override
			public int compare(Student o1, Student o2) {
				if(o1.marks<o2.marks) {
					return -1;
				}else if(o1.marks>o2.marks)
					return +1;
				else
				return 0;
			}
			
		};
		Collections.sort(Student,c);
		
		for( std s:Student)
		
	}

}
