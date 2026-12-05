package com.collections;

import java.util.HashMap;
import java.util.Map;

public class VowelsNConsonants {

	public static void main(String[] args) {
		String str = "mahalakshmi";
		Map<Character, Integer> map = new HashMap<>();
		Map<Character, Integer> consonantsMap = new HashMap<>();
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
				if (!map.containsKey(ch)) {
					map.put(ch, 1);
				} else {
					map.put(ch, map.get(ch) + 1);
				}
			} else {
				if (!map.containsKey(ch)) {
					consonantsMap.put(ch, 1);
				} else {
					consonantsMap.put(ch, map.get(ch) + 1);
				}
			}

		}
		System.out.println(map);
		System.out.println(consonantsMap);

	}

}
