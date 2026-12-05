package gutPractice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Stream12 {

	public static void main(String[] args) {
		List<String> names=Arrays.asList("mahee","narsii","sai");
		List<String>length=names.stream()
				   .filter(n->n.length()>4)
				   .collect(Collectors.toList());
		
		System.out.println(length);

	}

}
