package gutPractice;


import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Stream23 {
	
	public static void main(String [] args) {
	
	String str="banana";
	Map<Character,Long> result= str.chars()
                                .mapToObj(c->(char)c)	
                                .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
	                        
	System.out.println(result);

}
}
