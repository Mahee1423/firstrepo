package gutPractice;

import java.util.Arrays;
import java.util.List;

public class Stream09 {

	public static void main(String[] args) {
		
		List<Integer> nums=Arrays.asList(20,12,34,89);
		
		int sum=nums.stream()
				.filter(n ->n%2==0)
				.reduce(0, (a,b)->a+b);
		
		System.out.println(sum);

	}

}
