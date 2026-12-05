package gutPractice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Stream05 {

	public static void main(String[] args) {
		
		List<Integer> nums=Arrays.asList(2,3,4,5,6,7);
		long count=nums.stream()
		            .filter(n -> n%2==0)
		            .count();
		System.out.println(count);
		            
	}
}
