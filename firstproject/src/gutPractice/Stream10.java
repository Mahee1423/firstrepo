package gutPractice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Stream10 {

	public static void main(String[] args) {
		
		List<String> name=Arrays.asList("java","python","html","css");
		
		List <String> result=name.stream()
				     .map(n->n.toUpperCase())
		             .collect(Collectors.toList());
		
		
		System.out.println(result);
		             
		             
		

	}

}
