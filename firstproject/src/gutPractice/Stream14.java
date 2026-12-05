package gutPractice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Stream14 {

	public static void main(String[] args) {
		
		List<Integer> nums=Arrays.asList(20,20,30,40,40,50);
		
		int sechighest=nums.stream()
				.distinct()
				       .sorted(Comparator.reverseOrder())
				       .skip(2)
				       .findFirst()
				       .orElse(0);
		 System.out.println(sechighest);
	}

}
