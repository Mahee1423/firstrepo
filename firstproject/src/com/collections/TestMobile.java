package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestMobile {

	public static void main(String[] args) {
		Mobile m1=new Mobile("iphone15","apple",60000.00);
		Mobile m2=new Mobile("samsungS22","samsung",65000.00);
		Mobile m3=new Mobile("f19","oppo",30000.00);
		Mobile m4=new Mobile("y23","vivo",40000.00);
		
		List<Mobile> MobileList=new ArrayList<>();
		MobileList.add(m1);
		MobileList.add(m2);
		MobileList.add(m3);
		MobileList.add(m4);
		
		for(Mobile m:MobileList) {
			System.out.println(m);
		}

	}

}
