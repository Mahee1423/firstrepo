package gutPractice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Stream02 {

	public static void main(String[] args) {
		 
		List<Integer> numbers= Arrays.asList(2,3,4,5);
		 
		  List<Integer> mul=numbers.stream()
				            .map(n -> n*3)
				            .collect(Collectors.toList());
		  
		  System.out.println(mul);

	}

}
