package gutPractice;

import java.util.Arrays;
import java.util.List;

public class Stream08 {

	public static void main(String[] args) {
		List<Integer> nums=Arrays.asList(20,30,40,50);
		
		int sum=nums.stream()
				.reduce(0, (a,b) -> a+b);
		
		System.out.println(sum);
		
	}

}
