package gutPractice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Stream11 {

	public static void main(String[] args) {
		
		List<String> names=Arrays.asList("anil","amar","anikth","adam","mahee");
		
		List<String> result=names.stream()
				            .filter(n->n.startsWith("a"))
				            .collect(Collectors.toList());
		
		System.out.println(result);
	}

}
