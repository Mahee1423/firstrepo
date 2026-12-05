package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestEmployee {

	public static void main(String[] args) {
		Employee e1=new Employee("mahee",101,2000);
		Employee e2=new Employee("swathi",102,20800);
		Employee e3=new Employee("sai",103,20000);
		Employee e4=new Employee("vinay",104,2000);
		
		List<Employee> EmployeeList=new ArrayList<Employee>();
		EmployeeList.add(e1);
		EmployeeList.add(e2);
		EmployeeList.add(e3);
		EmployeeList.add(e4);
		Collections.sort(EmployeeList);
		
		for( Employee e:EmployeeList) {
			System.out.println(e);
		}
	}
    
}
