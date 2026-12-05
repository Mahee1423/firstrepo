package gutPractice;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Stream24 {

	public static void main(String[] args) {
		
		String str="programming";
		                List<Character> result=str.chars()
	                                .mapToObj(c->(char)c)	
	                                .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()))
	                                .entrySet()
	                                .stream()
	                                .filter(entry->entry.getValue()>1)
	                                .map(entry -> entry.getKey())
	                                .collect(Collectors.toList());
		                
		                System.out.println(result);
	                                
	                                
	                            
		
		                        
	
		
	}

}
