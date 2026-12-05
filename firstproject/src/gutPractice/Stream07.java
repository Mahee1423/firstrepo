package gutPractice;

import java.util.Arrays;
import java.util.List;

public class Stream07 {

	public static void main(String[] args) {
	
		List<Integer> nums=Arrays.asList(33,22,44,55);
		
		int max= nums.stream()
//				     .max(Integer:: compareTo)
				     .min(Integer:: compareTo)
				     .orElse(0);
		
		System.out.println(max);

	}

}
