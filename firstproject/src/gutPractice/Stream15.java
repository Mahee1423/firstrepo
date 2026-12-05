package gutPractice;

import java.util.stream.IntStream;

public class Stream15 {

	public static void main(String[] args) {
		
		String str="hello";
		String reverse=IntStream.range(0, str.length())
				    .mapToObj(i -> String.valueOf(str.charAt(i)))
				    .reduce("", (a,b) ->b+a);
		
		System.out.println(reverse);
		
		
	}

}
