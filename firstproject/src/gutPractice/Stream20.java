package gutPractice;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Stream20 {

	public static void main(String[] args) {
		
		
	
		String str="banana";
		Map<Character,Long> count=str.chars()
				                     .mapToObj(c->(char)c)
				                     .collect(Collectors.groupingBy(c->c,LinkedHashMap::new,Collectors.counting()));
		
		
		System.out.println(count);
				                     
		
		
	}

}
