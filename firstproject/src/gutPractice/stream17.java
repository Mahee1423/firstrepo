package gutPractice;

import java.util.stream.Collectors;

public class stream17 {

	public static void main(String[] args) {
		
		String str="banana";
		
		String dup=str.chars()
				    .mapToObj(c->String.valueOf((char)c))
				    .distinct()
				    .collect(Collectors.joining());
		
		
		System.out.println(dup);
		

	}

}
