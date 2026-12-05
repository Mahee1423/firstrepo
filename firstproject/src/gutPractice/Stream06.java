package gutPractice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Stream06 {

	public static void main(String[] args) {
		  
		List<Integer> nums=Arrays.asList(12,33,12,18,19,44);
		List<Integer> res=nums.stream()
				          .filter(n ->String.valueOf(n).startsWith("1"))
				          .collect(Collectors.toList());
		
		System.out.println(res);

	}

}
