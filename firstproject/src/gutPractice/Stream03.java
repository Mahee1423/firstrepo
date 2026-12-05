package gutPractice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Stream03 {

	public static void main(String[] args) {
		  
		List<Integer> nums= Arrays.asList(2,5,7,4,9,6);
		 
		List<Integer> result= nums.stream()
				              .filter(n -> n>5)
				              .map(n -> n*2)
				              .collect(Collectors.toList());
		
		System.out.println(result);
	}

}
