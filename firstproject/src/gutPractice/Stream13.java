package gutPractice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Stream13 {

	public static void main(String[] args) {
		List<Integer> nums=Arrays.asList(20,33,55,66,77,88);
		
		List<Integer> sorted=nums.stream()
				             .sorted(Comparator.reverseOrder())
				             .collect(Collectors.toList());
		
		System.out.println(sorted);
	}

}
