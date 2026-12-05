package com.collections;

import java.util.HashMap;
import java.util.Map;

public class CharFreq {

	public static void main(String[] args) {
		String str="banana";
    	Map<Character,Integer> map=new HashMap<>();
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			
			
			if(!map.containsKey(ch)) {
				map.put(ch, 1);
			}
			else {
				map.put(ch, map.get(ch)+1);
			}
			
		
  
		}
		System.out.println(map);
	

	}

}
